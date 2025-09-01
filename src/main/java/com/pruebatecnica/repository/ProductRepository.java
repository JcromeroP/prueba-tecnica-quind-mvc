package com.pruebatecnica.repository;

import com.pruebatecnica.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProductRepository extends JpaRepository<ProductEntity, Long> {

    Optional<ProductEntity> findProductEntityByAccountNumber(String accountNumber);
    Boolean existsByAccountNumber(String accountNumber);
}
