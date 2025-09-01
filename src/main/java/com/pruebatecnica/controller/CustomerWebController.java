package com.pruebatecnica.controller;

import com.pruebatecnica.dto.CustomerDto;
import com.pruebatecnica.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.validation.Valid;

@Controller
@RequiredArgsConstructor
public class CustomerWebController {

    private final CustomerService customerService;

    @GetMapping("/customers/new")
    public String newCustomerForm(Model model) {
        model.addAttribute("customer", new CustomerDto());
        return "customer-form";
    }

    @PostMapping("/customers")
    public String createCustomer(@Valid @ModelAttribute("customer") CustomerDto customerDto, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "customer-form";
        }
        Object response = customerService.createCustomer(customerDto);
        model.addAttribute("message", response);
        return "customer-success";
    }
}



