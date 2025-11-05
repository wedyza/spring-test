package com.example.receiver.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.receiver.models.Role;
import java.util.List;


public interface  RoleRepository extends JpaRepository<Role, Long> {
    List<Role> findByCode(String code);
}
