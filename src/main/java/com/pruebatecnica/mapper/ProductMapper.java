package com.pruebatecnica.mapper;

import com.pruebatecnica.dto.ProductDto;
import com.pruebatecnica.entity.CustomerEntity;
import com.pruebatecnica.entity.ProductEntity;
import com.pruebatecnica.enums.AccountState;

import java.time.LocalDateTime;


public class ProductMapper {

    public static ProductEntity dtoToProductEntity(ProductDto productDto) {
        ProductEntity productEntity = new ProductEntity();
        productEntity.setAccountType(productDto.getAccountTypes());
        productEntity.setAccountState(AccountState.ACTIVE);
        productEntity.setBalance(productDto.getBalance());
        productEntity.setAccountNumber(productDto.getAccountNumber());
        productEntity.setCustomerEntity(CustomerEntity
                .builder()
                .id(productDto.getCustomerId())
                .build());
        productEntity.setDateCreated(LocalDateTime.now());
        productEntity.setDateModified(null);
        productEntity.setGmfExempt(productDto.isGmfExempt());
        return productEntity;
    }

}
