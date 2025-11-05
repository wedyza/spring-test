package com.example.receiver.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.receiver.models.Employee;
import com.example.receiver.models.Role;

import java.util.List;


public interface EmployeeRepository extends JpaRepository<Employee, Long>{
    List<Employee> findByRole(Role role);
    List<Employee> findByCode(String code);

    @Query("SELECT e.code FROM Employee as e")
    List<String> findAllCodes();
}
