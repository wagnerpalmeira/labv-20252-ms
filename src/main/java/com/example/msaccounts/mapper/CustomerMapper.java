package com.example.msaccounts.mapper;

import com.example.msaccounts.dto.input.CreateCustomerDTO;
import com.example.msaccounts.dto.output.CustomerResponseDto;
import com.example.msaccounts.model.Customer;
import org.springframework.stereotype.Component;

@Component
public class CustomerMapper {

    public Customer fromCreateDtoToEntity(CreateCustomerDTO customerRequestDto) {
        return new Customer(
                customerRequestDto.name(),
                customerRequestDto.email(),
                customerRequestDto.mobileNumber(),
                customerRequestDto.password()
        );
    }

    public CustomerResponseDto fromEntityToDto(Customer customer) {
        return new CustomerResponseDto(
                customer.getId(),
                customer.getEmail(),
                customer.getName(),
                customer.getMobileNumber()
        );
    }

}

