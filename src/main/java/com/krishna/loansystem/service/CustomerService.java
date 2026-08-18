package com.krishna.loansystem.service;
import com.krishna.loansystem.exception.ResourceNotFoundException;
import com.krishna.loansystem.model.Customer;
import com.krishna.loansystem.repository.CustomerRepository;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class CustomerService {
    private final CustomerRepository customerRepository;
    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }
       
    public Customer createCustomer(Customer customer) {
        return customerRepository.save(customer);
    }
    
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }
    
    public Customer getCustomerById(Long id) {
        return customerRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Customer " + id + " not found"));
    }
}