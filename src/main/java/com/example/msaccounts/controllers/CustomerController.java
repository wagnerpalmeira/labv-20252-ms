package com.example.msaccounts.controllers;

import com.example.msaccounts.Service.CustomerService;
import com.example.msaccounts.dto.input.CreateCustomerDTO;
import com.example.msaccounts.dto.output.CustomerResponseDto;
import com.example.msaccounts.mapper.CustomerMapper;
import com.example.msaccounts.model.Customer;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@Tag(
        name = "CRUD REST APIs for Customers",
        description = "CRUD REST APIs to CREATE, UPDATE, FETCH AND DELETE account details"
)
@RestController
@RequestMapping("/api/v1/customers")
public class CustomerController {

    private final CustomerService customerService;
    private final CustomerMapper customerMapper;

    public CustomerController(CustomerService customerService, CustomerMapper customerMapper) {
        this.customerService = customerService;
        this.customerMapper = customerMapper;
    }

    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "HTTP Status CREATED"
            ),
    })
    @PostMapping
    public ResponseEntity<Void> create(@RequestBody @Valid CreateCustomerDTO customerDto) {
        Customer customer = customerMapper.fromCreateDtoToEntity(customerDto);
        var customerCreated = customerService.createCustomer(customer);
        URI location = URI.create("/customers/" + customerCreated.getId());
        return ResponseEntity.created(location).build();
    }

    @GetMapping
    public ResponseEntity<List<CustomerResponseDto>> list() {
        var customers = customerService.listAll();
        var customersDto = customers.stream().map(
                (customer -> customerMapper.fromEntityToDto(customer))
        ).toList();
        return ResponseEntity.ok().body(customersDto);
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
