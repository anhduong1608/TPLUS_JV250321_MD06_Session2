package edu.service;

import edu.model.entity.Customer;
import edu.model.entity.CustomerStatus;

import java.util.List;
import java.util.Optional;

public interface CustomerService {
    List<Customer> findAll();
    Optional<Customer> findById(Long id);
    Customer save(Customer customer);
    Customer update(Long customerId,Customer customer);
    void delete(Long customerId);
    Optional<Customer> updateStatus(Long customerId, CustomerStatus status);
}
