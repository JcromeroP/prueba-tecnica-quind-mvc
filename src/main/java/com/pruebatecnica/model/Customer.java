package com.pruebatecnica.model;

import com.pruebatecnica.enums.IdentificationType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;


@EqualsAndHashCode(callSuper = true)
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "customer")
public class Customer extends BaseEntity {

    @Enumerated(EnumType.STRING)
    @Column(name = "identification_type")
    private IdentificationType identificationType;

    @Column(name = "identification_number", unique = true)
    private String identificationNumber;

    @Column(name = "customer_name")
    private String customerName;

    @Column(name = "customer_name")
    private String customerSurname;

    @Column(name = "customer_email", unique = true)
    private String customerEmail;

    @Column(name = "date_of_birth")
    private LocalDate dateOfBirth;

    @OneToMany(mappedBy = "customer_id", cascade = CascadeType.ALL)
    private List<Product> productList;
}
