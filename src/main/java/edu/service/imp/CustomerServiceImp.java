package edu.service.imp;


import edu.model.entity.Customer;
import edu.model.entity.CustomerStatus;
import edu.repo.CustomerRepository;
import edu.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerServiceImp implements CustomerService {

    @Autowired
    private CustomerRepository customerRepository;
    @Override
    public List<Customer> findAll() {
        return customerRepository.findAll();
    }

    @Override
    public Optional<Customer> findById(Long id) {
        return customerRepository.findById(id);
    }


    @Override
    public Customer save(Customer customer) {
        return customerRepository.save(customer);
    }

    @Override
    public Customer update(Long customerId, Customer customer) {
        return null;
    }


    @Override
    public void delete(Long customerId) {
        customerRepository.deleteByCustomerId(customerId);
    }

    @Override
    public Optional<Customer> updateStatus(Long customerId, CustomerStatus status) {
        return customerRepository.findById(customerId).map(customer -> {
            customer.setStatus(status);
            return customerRepository.save(customer);
        });
    }
}
