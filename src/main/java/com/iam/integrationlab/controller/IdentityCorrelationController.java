package com.iam.integrationlab.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.iam.integrationlab.correlation.IdentityCorrelationService;

@RestController
@RequestMapping("/correlation")
public class IdentityCorrelationController {

    private final IdentityCorrelationService correlationService;

    public IdentityCorrelationController(IdentityCorrelationService correlationService){
        this.correlationService= correlationService;

    }

    @GetMapping()
    public Map<String, Object> correlateAccounts(){
        return correlationService.correlateAccounts();
    }






    
}
