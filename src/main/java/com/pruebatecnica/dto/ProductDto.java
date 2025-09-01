package com.pruebatecnica.dto;

import com.pruebatecnica.enums.AccountState;
import com.pruebatecnica.enums.AccountType;
import com.pruebatecnica.entity.BaseEntity;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductDto extends BaseEntity {

    private String accountType;
    private String accountNumber;
    private AccountState accountState;
    private BigDecimal balance;
    private boolean gmfExempt;
    private Long customerId;
    private AccountType accountTypes;

}
