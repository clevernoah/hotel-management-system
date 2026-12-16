
package com.hotel.management.bootstrap;

import com.hotel.management.role.Role;
import com.hotel.management.role.RoleRepository;
import com.hotel.management.user.User;
import com.hotel.management.user.UserRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class AdminAccountInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminAccountInitializer(
            UserRepository userRepository,
            RoleRepository roleRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {

        // Do not create another administrator if users already exist.
        if (userRepository.count() > 0) {
            System.out.println("User accounts already exist. Skipping admin setup.");
            return;
        }

        String username = System.getenv("ADMIN_USERNAME");
        String email = System.getenv("ADMIN_EMAIL");
        String password = System.getenv("ADMIN_PASSWORD");

        if (username == null || username.isBlank()
                || email == null || email.isBlank()
                || password == null || password.length() < 12) {

            throw new IllegalStateException(
                "Set ADMIN_USERNAME, ADMIN_EMAIL and ADMIN_PASSWORD. "
                + "The password must contain at least 12 characters."
            );
        }

        Role adminRole = roleRepository.findByRoleName("SUPER_ADMIN")
                .orElseThrow(() ->
                    new IllegalStateException("SUPER_ADMIN role not found.")
                );

        User admin = new User();

        admin.setUsername(username);
        admin.setEmail(email);
        admin.setPasswordHash(passwordEncoder.encode(password));
        admin.setRole(adminRole);
        admin.setActive(true);

        userRepository.save(admin);

        System.out.println("Initial SUPER_ADMIN account created successfully.");
    }
}
