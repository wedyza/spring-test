package com.example.receiver.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.receiver.models.Employee;
import com.example.receiver.models.Role;
import com.example.receiver.repositories.EmployeeRepository;
import com.example.receiver.repositories.RoleRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class EmployeeService {
    @Autowired
    private EmployeeRepository employeeRepository;
    
    @Autowired
    private RoleRepository roleRepository;

    public List<Employee> findAll(){
        return employeeRepository.findAll();
    }

    public Employee findById(Long id){
        return employeeRepository.findById(id).orElseThrow( () -> new EntityNotFoundException("There is no employee with that ID!"));
    }

    public List<Employee> saveAll(List<Employee> employees){
        employees.forEach((employee) -> save(employee));
        return employees;
    }

    public List<String> findAllCodes(){
        return employeeRepository.findAllCodes();
    }

    public Employee save(Employee employee){
        List<Role> roles = roleRepository.findByCode(employee.getRole().getCode());
        
        Role role;
        if (roles.isEmpty()) {
            role = roleRepository.save(employee.getRole());
            roleRepository.flush();
        } else {
            role = roles.get(0);
        }
        employee.setRole(role);
        return employeeRepository.save(employee);
    }

    public void delete(Employee employee){
        employeeRepository.delete(employee);
    }

    public void deleteById(Long id){
        employeeRepository.deleteById(id);
    }
}
