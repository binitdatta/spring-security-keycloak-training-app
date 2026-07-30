package com.example.securitytraining.customer;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CustomerDataInitializer {

    @Bean
    CommandLineRunner seedCustomers(CustomerRepository repository) {
        return args -> {
            if (repository.count() > 0) {
                return;
            }
            repository.save(new Customer("CUST-1001", "Ava", "Johnson", "ava.johnson@example.com",
                    "BlueSky Retail", CustomerStatus.ACTIVE));
            repository.save(new Customer("CUST-1002", "Liam", "Patel", "liam.patel@example.com",
                    "Northstar Manufacturing", CustomerStatus.ACTIVE));
            repository.save(new Customer("CUST-1003", "Sophia", "Williams", "sophia.williams@example.com",
                    "Summit Healthcare", CustomerStatus.ACTIVE));
            repository.save(new Customer("CUST-1004", "Noah", "Garcia", "noah.garcia@example.com",
                    "Riverbank Financial", CustomerStatus.INACTIVE));
            repository.save(new Customer("CUST-1005", "Mia", "Chen", "mia.chen@example.com",
                    "Vertex Commerce", CustomerStatus.ACTIVE));
        };
    }
}
