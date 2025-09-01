package com.pruebatecnica.controller;

import com.pruebatecnica.dto.EditAccountStatusDto;
import com.pruebatecnica.dto.ProductDto;
import com.pruebatecnica.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.validation.Valid;

@Controller
@RequiredArgsConstructor
public class ProductWebController {

    private final ProductService productService;

    @GetMapping("/accounts/new")
    public String newAccountForm(Model model) {
        model.addAttribute("product", new ProductDto());
        return "account-form";
    }

    @PostMapping("/accounts")
    public String createAccount(@Valid @ModelAttribute("product") ProductDto productDto, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "account-form";
        }
        Object response = productService.accountCreate(productDto);
        model.addAttribute("message", response);
        return "account-success";
    }

    @GetMapping("/accounts/status")
    public String editStatusForm(Model model) {
        model.addAttribute("editStatus", EditAccountStatusDto.builder().build());
        return "account-status-form";
    }

    @PostMapping("/accounts/status")
    public String updateStatus(@Valid @ModelAttribute("editStatus") EditAccountStatusDto editAccountStatusDto, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "account-status-form";
        }
        Object response = productService.accountStateUpdate(editAccountStatusDto);
        model.addAttribute("message", response);
        return "account-success";
    }

    @GetMapping("/accounts/consign")
    public String consignForm() {
        return "account-consign-form";
    }

    @PostMapping("/accounts/consign")
    public String consignSubmit(String accountNumber, java.math.BigDecimal balance, Model model) {
        Object response = productService.consignMoney(accountNumber, balance);
        model.addAttribute("message", response);
        return "account-success";
    }

    @GetMapping("/accounts/withdraw")
    public String withdrawForm() {
        return "account-withdraw-form";
    }

    @PostMapping("/accounts/withdraw")
    public String withdrawSubmit(String accountNumber, java.math.BigDecimal balance, Model model) {
        Object response = productService.withdrawMoney(accountNumber, balance);
        model.addAttribute("message", response);
        return "account-success";
    }

    @GetMapping("/accounts/transfer")
    public String transferForm() {
        return "account-transfer-form";
    }

    @PostMapping("/accounts/transfer")
    public String transferSubmit(String accountOrigin, String accountDestination, java.math.BigDecimal balance, Model model) {
        Object response = productService.transferMoney(accountOrigin, accountDestination, balance);
        model.addAttribute("message", response);
        return "account-success";
    }
}


