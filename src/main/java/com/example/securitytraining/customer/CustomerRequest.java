package com.example.securitytraining.customer;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class CustomerRequest {

    @NotBlank
    @Size(max = 30)
    private String customerNumber;

    @NotBlank
    @Size(max = 80)
    private String firstName;

    @NotBlank
    @Size(max = 80)
    private String lastName;

    @NotBlank
    @Email
    @Size(max = 180)
    private String email;

    @NotBlank
    @Size(max = 160)
    private String company;

    @NotNull
    private CustomerStatus status = CustomerStatus.ACTIVE;

    public CustomerRequest() {
    }

    public static CustomerRequest from(Customer customer) {
        CustomerRequest request = new CustomerRequest();
        request.setCustomerNumber(customer.getCustomerNumber());
        request.setFirstName(customer.getFirstName());
        request.setLastName(customer.getLastName());
        request.setEmail(customer.getEmail());
        request.setCompany(customer.getCompany());
        request.setStatus(customer.getStatus());
        return request;
    }

    public String getCustomerNumber() { return customerNumber; }
    public void setCustomerNumber(String customerNumber) { this.customerNumber = customerNumber; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getCompany() { return company; }
    public void setCompany(String company) { this.company = company; }
    public CustomerStatus getStatus() { return status; }
    public void setStatus(CustomerStatus status) { this.status = status; }
}
