package com.example.securitytraining.customer;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
    boolean existsByCustomerNumberIgnoreCase(String customerNumber);
    boolean existsByEmailIgnoreCase(String email);
    boolean existsByCustomerNumberIgnoreCaseAndIdNot(String customerNumber, Long id);
    boolean existsByEmailIgnoreCaseAndIdNot(String email, Long id);
    List<Customer> findAllByOrderByIdAsc();
}
