package com.iam.integrationlab.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.iam.integrationlab.connector.jdbc.EmployeeAccount;
import com.iam.integrationlab.connector.jdbc.EmployeeAccountRepository;

@RestController
@RequestMapping("/accounts")
public class EmployeeAccountController {

    private final EmployeeAccountRepository accountRepository;

    public EmployeeAccountController(EmployeeAccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @GetMapping
    public List<EmployeeAccount> getAllAccounts() {
        return accountRepository.findAllAccounts();
    }

    @GetMapping("/department/{department}")
    public List<EmployeeAccount> getAccountsByDepartment(@PathVariable String department) {
        return accountRepository.findAllAccountsByDepartment(department);
    }

    @GetMapping("/{employeeId}")
    public EmployeeAccount getAccountByEmployeeId(@PathVariable int employeeId) {

        return accountRepository.findAccountByEmployeeId(employeeId);
    }

    

}