package com.pruebatecnica.controller;

import com.pruebatecnica.dto.CustomerDto;
import com.pruebatecnica.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/customer")
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping("/create")
    public Object createCustomer(@RequestBody CustomerDto customerDto) {
        return customerService.createCustomer(customerDto);
    }

    @PatchMapping("/update/{identificationNumber}")
    public Object updateCustomer(@PathVariable String identificationNumber, @RequestBody CustomerDto customerDto) {
        return customerService.updateCustomer(identificationNumber, customerDto);
    }

    @DeleteMapping("/delete/{identificationNumber}")
    public String deleteCustomer(@PathVariable String identificationNumber) {
        return customerService.deleteCustomer(identificationNumber);
    }

}
