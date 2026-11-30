package com.iam.integrationlab.correlation;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import java.util.HashMap;

import com.iam.integrationlab.connector.jdbc.EmployeeAccount;
import com.iam.integrationlab.connector.jdbc.EmployeeAccountRepository;
import com.iam.integrationlab.identity.IdentityRepository;
import com.iam.integrationlab.identity.Identity;

@Service 
public class IdentityCorrelationService {

    private final IdentityRepository identityRepository;
    private final EmployeeAccountRepository accountRepository;

    public IdentityCorrelationService(IdentityRepository identityRepository, EmployeeAccountRepository accountRepository){


        this.identityRepository = identityRepository;
        this.accountRepository = accountRepository;

    }

    public Map<String, Object> correlateAccounts(){

        List<Identity> identities=identityRepository.findAllIdentities();
        List<EmployeeAccount> accounts=accountRepository.findAllAccounts();

        Map<Integer, Identity> identityMap = new HashMap();

        for(Identity identity : identities){
            identityMap.put(identity.getEmployeeId(), identity);
        }

        
        Map<String, Object> result= new HashMap<>();

        int matchedCount=0;
        int unmatchedCount=0;

        for(EmployeeAccount account: accounts){

            Identity identity=identityMap.get(account.getEmployeeId());

            if(identity!= null){

                matchedCount++;
                System.out.println("MATCHED: "+account.getUsername()+" belongs to "+identity.getFullName());
            } else{
                unmatchedCount++;
                System.out.println("UNMATCHED ACCOUNT: "+account.getUsername());
            }

        }

        result.put("total identities",identities.size());
        result.put("total accounts",accounts.size());
        result.put("matched accounts",matchedCount);
        result.put("unmatched accounts",unmatchedCount);
        return result;
    }

}
