package com.pruebatecnica.service;

import com.pruebatecnica.dto.CustomerDto;
import com.pruebatecnica.dto.EditAccountStatusDto;
import com.pruebatecnica.dto.ProductDto;

import java.math.BigDecimal;

public interface CustomerService {

    Object createCustomer(CustomerDto customerDto);

    Object updateCustomer(String identificationNumber, CustomerDto customerDto);

    String deleteCustomer(String identificationNumber);

}
