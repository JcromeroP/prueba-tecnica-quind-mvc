package com.pruebatecnica.service;

import com.pruebatecnica.dto.EditAccountStatusDto;
import com.pruebatecnica.dto.ProductDto;

import java.math.BigDecimal;

public interface ProductService {

    Object accountCreate(ProductDto productDto);
    Object accountStateUpdate(EditAccountStatusDto editAccountStatusDto);
    Object accountCanceled(EditAccountStatusDto editAccountStatusDto);
    Object consignMoney(String accountNumber, BigDecimal balance);
    Object withdrawMoney(String accountNumber, BigDecimal balance);
    Object transferMoney(String accountOrigin, String accountDestination, BigDecimal balance);

}
