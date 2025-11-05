package com.example.receiver.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.receiver.dto.EmployeeTransfer;

@Service
public class Rest1CService {

    @Autowired
    private RestTemplate restTemplate;
    
    

    public Rest1CService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<EmployeeTransfer> getEmployees(){
        var response = restTemplate.exchange(
            "http://localhost/testbase/hs/api/employees/",
            HttpMethod.GET, 
            null, 
            new ParameterizedTypeReference<List<EmployeeTransfer>>(){}
        );
        List<EmployeeTransfer> contents = response.getBody();

        return contents;
    }
    
}
