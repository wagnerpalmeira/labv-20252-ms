package com.example.msaccounts.Service;

import com.example.msaccounts.model.Customer;
import com.example.msaccounts.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public Customer createCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    public Customer updateCustomer(UUID id, Customer requestCustomer) {
        Optional<Customer> optionalCustomer = customerRepository.findById(id);
        if(optionalCustomer.isEmpty()) {
            throw new RuntimeException("Cliente não encontrado!");
        }
        Customer customer = optionalCustomer.get();
        customer.setEmail(requestCustomer.getEmail());
        customer.setName(requestCustomer.getName());
        customer.setMobileNumber(requestCustomer.getMobileNumber());
        customerRepository.save(customer);
        return customer;
    }

    public List<Customer> listAll() {
        return customerRepository.findAll();
    }

    public Customer findById(UUID id) {
        Optional<Customer> optionalCustomer = customerRepository.findById(id);
        if(optionalCustomer.isEmpty()) {
            throw new RuntimeException("Cliente não encontrado!");
        }

        return optionalCustomer.get();
    }

    public void deleteById(UUID id) {
        Optional<Customer> optionalCustomer = customerRepository.findById(id);
        if(optionalCustomer.isPresent()) {
            customerRepository.delete(optionalCustomer.get());
        }
    }
}
