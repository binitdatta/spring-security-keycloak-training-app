package com.example.securitytraining.customer;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public List<CustomerResponse> findAll() {
        return customerRepository.findAllByOrderByIdAsc().stream()
                .map(CustomerResponse::from)
                .toList();
    }

    public CustomerResponse findById(Long id) {
        return CustomerResponse.from(getEntity(id));
    }

    public Customer getEntity(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException(id));
    }

    @Transactional
    public CustomerResponse create(CustomerRequest request) {
        validateUnique(request, null);
        Customer customer = new Customer(
                normalize(request.getCustomerNumber()),
                normalize(request.getFirstName()),
                normalize(request.getLastName()),
                normalize(request.getEmail()).toLowerCase(),
                normalize(request.getCompany()),
                request.getStatus()
        );
        return CustomerResponse.from(customerRepository.save(customer));
    }

    @Transactional
    public CustomerResponse update(Long id, CustomerRequest request) {
        Customer customer = getEntity(id);
        validateUnique(request, id);
        customer.update(
                normalize(request.getCustomerNumber()),
                normalize(request.getFirstName()),
                normalize(request.getLastName()),
                normalize(request.getEmail()).toLowerCase(),
                normalize(request.getCompany()),
                request.getStatus()
        );
        return CustomerResponse.from(customer);
    }

    @Transactional
    public void delete(Long id) {
        Customer customer = getEntity(id);
        customerRepository.delete(customer);
    }

    private void validateUnique(CustomerRequest request, Long existingId) {
        boolean duplicateNumber = existingId == null
                ? customerRepository.existsByCustomerNumberIgnoreCase(request.getCustomerNumber())
                : customerRepository.existsByCustomerNumberIgnoreCaseAndIdNot(request.getCustomerNumber(), existingId);
        if (duplicateNumber) {
            throw new DuplicateCustomerException("Customer number already exists: " + request.getCustomerNumber());
        }

        boolean duplicateEmail = existingId == null
                ? customerRepository.existsByEmailIgnoreCase(request.getEmail())
                : customerRepository.existsByEmailIgnoreCaseAndIdNot(request.getEmail(), existingId);
        if (duplicateEmail) {
            throw new DuplicateCustomerException("Customer email already exists: " + request.getEmail());
        }
    }

    private String normalize(String value) {
        return value == null ? null : value.trim();
    }
}
