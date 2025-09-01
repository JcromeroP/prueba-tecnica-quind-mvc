package com.pruebatecnica.service.impl;

import com.pruebatecnica.dto.ProductDto;
import com.pruebatecnica.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class AccountServiceImplTest {
    @Mock
    private ProductRepository productRepository;
    @InjectMocks
    private AccountServiceImpl accountServiceImpl;

    @Test
    void createSavingsAccountNegative() {
        ProductDto productDto = ProductDto.builder()
                .balance(BigDecimal.valueOf(-11000))
                .build();
        
        Object result = accountServiceImpl.createSavingsAccount(productDto);
        
        assertNotNull(result);
        assertEquals("A savings account balance cannot be less than $0.", result);
    }
    
    @Test
    void createSavingsAccountPositive() {
        ProductDto productDto = ProductDto.builder()
                .balance(BigDecimal.valueOf(11000))
                .build();
        
        when(productRepository.existsByAccountNumber(any())).thenReturn(false);
        when(productRepository.save(any())).thenReturn(null);
        
        Object result = accountServiceImpl.createSavingsAccount(productDto);
        
        assertNotNull(result);
        assertEquals(" Account Created.", result);
    }
    
    @Test
    void createCurrentAccountPositive() {
        ProductDto productDto = ProductDto.builder()
                .balance(BigDecimal.valueOf(11000))
                .build();
        
        when(productRepository.existsByAccountNumber(any())).thenReturn(false);
        when(productRepository.save(any())).thenReturn(null);
        
        Object result = accountServiceImpl.createCurrentAccount(productDto);
        
        assertNotNull(result);
        assertEquals(" Account Created.", result);
    }
    
    @Test
    void generateRandomNumber() {
        when(productRepository.existsByAccountNumber(any())).thenReturn(false);
        
        String result = accountServiceImpl.generateNumberAccountRandom("53");
        
        assertNotNull(result);
        assertTrue(result.startsWith("53"));
        assertEquals(10, result.length());
    }
    
    @Test
    void generateRandomNumberD() {
        when(productRepository.existsByAccountNumber(any())).thenReturn(true);
        
        String result = accountServiceImpl.generateNumberAccountRandom("53");
        
        assertNotNull(result);
        assertTrue(result.startsWith("53"));
        assertEquals(10, result.length());
    }
}
