package com.cybertel.warehouse.config;

import com.cybertel.warehouse.model.Role;
import com.cybertel.warehouse.model.UserAccount;
import com.cybertel.warehouse.repository.UserAccountRepository;
import com.cybertel.warehouse.security.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initUsers(UserAccountRepository repo) {
        return args -> {
            if (repo.count() == 0) {
                repo.save(new UserAccount("staff", "staff123", Role.WAREHOUSE_STAFF));
                repo.save(new UserAccount("manager", "manager123", Role.WAREHOUSE_MANAGER));
            }
        };
    }
}
