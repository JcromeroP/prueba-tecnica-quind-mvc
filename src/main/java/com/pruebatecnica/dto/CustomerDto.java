package com.pruebatecnica.dto;


import com.fasterxml.jackson.annotation.JsonIgnore;
import com.pruebatecnica.enums.IdentificationType;
import com.pruebatecnica.entity.BaseEntity;
import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CustomerDto extends BaseEntity {

    private IdentificationType identificationTypeEnum;
    private String identificationNumber;
    private String customerName;
    private String customerSurname;
    private String customerEmail;
    private String dateOfBirth;
    @JsonIgnore
    private List<ProductDto> productDto;

}
