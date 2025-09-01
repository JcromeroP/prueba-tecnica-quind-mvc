package com.pruebatecnica.mapper;

import com.pruebatecnica.dto.CustomerDto;
import com.pruebatecnica.entity.CustomerEntity;

import java.time.LocalDateTime;

public class CustomerMapper {

    public static CustomerEntity dtoToCustomerEntity(CustomerDto customerDto) {
        CustomerEntity customerEntity = new CustomerEntity();
        customerEntity.setIdentificationType(customerDto.getIdentificationTypeEnum());
        customerEntity.setIdentificationNumber(customerDto.getIdentificationNumber());
        customerEntity.setCustomerName(customerDto.getCustomerName());
        customerEntity.setCustomerSurname(customerDto.getCustomerSurname());
        customerEntity.setCustomerEmail(customerDto.getCustomerEmail());
        customerEntity.setDateOfBirth(customerDto.getDateOfBirth());
        customerEntity.setDateCreated(LocalDateTime.now());
        customerEntity.setDateModified(null);
        return customerEntity;
    }
}
