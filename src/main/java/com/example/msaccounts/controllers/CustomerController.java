package com.example.msaccounts.controllers;

import com.example.msaccounts.Service.CustomerService;
import com.example.msaccounts.model.Customer;
import jakarta.websocket.server.PathParam;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping
    public ResponseEntity<Void> create(@RequestBody Customer customer) {
        var customerCreated = customerService.createCustomer(customer);
        URI location = URI.create("/customers/" + customerCreated.getId());
        return ResponseEntity.created(location).build();
    }

    @GetMapping
    public ResponseEntity<List<Customer>> list() {
        var customers = customerService.listAll();
        return ResponseEntity.ok().body(customers);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Customer> findById(@PathVariable("id") UUID id) {
        Customer customer = customerService.findById(id);
        return ResponseEntity.ok().body(customer);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removeById(@PathVariable("id") UUID id) {
        customerService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Customer> update(@PathVariable("id") UUID id, @RequestBody Customer customer) {
        var customerCreated = customerService.updateCustomer(id, customer);
        return ResponseEntity.ok().body(customerCreated);
    }

}
