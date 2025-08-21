package dev.forum_api.forum_api;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import dev.forum_api.forum_api.modules.user.models.ERole;
import dev.forum_api.forum_api.modules.user.models.Role;
import dev.forum_api.forum_api.modules.user.repository.RoleRepository;

@SpringBootApplication
public class ForumApiApplication {
    private static final Logger log = LoggerFactory.getLogger(ForumApiApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(ForumApiApplication.class, args);
        log.info("Forum API application started successfully");

    }

    @Bean
    public CommandLineRunner initRoles(RoleRepository roleRepository) {
        return args -> {
            if (roleRepository.findByName(ERole.ROLE_USER).isEmpty()) {
                roleRepository.save(new Role(null, ERole.ROLE_USER));
                System.out.println("Added ROLE_USER to database.");
            }
            if (roleRepository.findByName(ERole.ROLE_ADMIN).isEmpty()) {
                roleRepository.save(new Role(null, ERole.ROLE_ADMIN));
                System.out.println("Added ROLE_ADMIN to database.");
            }
        };
    }

}
