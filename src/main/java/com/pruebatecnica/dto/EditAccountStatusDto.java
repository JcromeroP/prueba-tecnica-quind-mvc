package com.pruebatecnica.dto;

import com.pruebatecnica.enums.AccountState;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class EditAccountStatusDto {

    private String accountNumber;

    @Enumerated(EnumType.STRING)
    private AccountState accountState;
}
