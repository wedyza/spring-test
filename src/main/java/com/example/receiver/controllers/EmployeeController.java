package com.example.receiver.controllers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.receiver.dto.EmployeeTransfer;
import com.example.receiver.models.Employee;
import com.example.receiver.repositories.EmployeeRepository;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.receiver.services.EmployeeService;
import com.example.receiver.services.KafkaProducerService;
import com.example.receiver.services.Rest1CService;



@RestController
@RequestMapping("employee")
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;
    
    @Autowired
    private Rest1CService rest1CService;
    
    @Autowired
    private KafkaProducerService kafkaProducerService;

    
    public EmployeeController(EmployeeService employeeService, Rest1CService rest1cService,
            KafkaProducerService kafkaProducerService) {
        this.employeeService = employeeService;
        rest1CService = rest1cService;
        this.kafkaProducerService = kafkaProducerService;
    }

    public EmployeeController() {
    }

    @GetMapping("/")
    public List<EmployeeTransfer> getAllEmployees() {
        var employees = rest1CService.getEmployees();
        List<String> codes = employeeService.findAllCodes();

        List<Employee> employeesToSave = new ArrayList<Employee>();
        for (EmployeeTransfer employee : employees){
            if (!codes.contains(employee.code)) {
                employeesToSave.add(new Employee(employee));
            }
        }
        employeeService.saveAll(employeesToSave);
        
        if (!employeesToSave.isEmpty()){
            kafkaProducerService.sendMessage("Created " + employeesToSave.size() + " employees.");
        }
        return employees;
    }

    
}
