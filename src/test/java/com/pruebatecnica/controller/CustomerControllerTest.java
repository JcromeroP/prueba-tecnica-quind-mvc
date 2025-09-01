package com.pruebatecnica.controller;

import com.pruebatecnica.dto.CustomerDto;
import com.pruebatecnica.enums.IdentificationType;
import com.pruebatecnica.service.CustomerService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

public class CustomerControllerTest {
    @Mock
    private CustomerService customerService;
    @InjectMocks
    private CustomerController customerController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void createCustomer() {
        CustomerDto customerDto = CustomerDto.builder()
                .customerName("Juan")
                .customerSurname("Romero")
                .customerEmail("jcr@col.com")
                .dateOfBirth("2002-11-26")
                .identificationTypeEnum(IdentificationType.CC)
                .build();
        customerController.createCustomer(customerDto);
    }

    @Test
    void updateCustomer() {
        CustomerDto customerDto = CustomerDto.builder()
                .customerName("Juan")
                .customerSurname("Romero")
                .customerEmail("jcr@col.com")
                .dateOfBirth("2002-11-26")
                .identificationTypeEnum(IdentificationType.CC)
                .build();
        customerController.updateCustomer(customerDto.getIdentificationNumber(), customerDto);

    }

    @Test
    void deleteCustomer() {
        CustomerDto customerDto = CustomerDto.builder()
                .customerName("Juan")
                .customerSurname("Romero")
                .customerEmail("jjj@jr.com")
                .dateOfBirth("2002-11-26")
                .identificationTypeEnum(IdentificationType.CC)
                .build();
        customerController.deleteCustomer(customerDto.getIdentificationNumber());
    }
}
