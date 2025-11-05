package com.example.receiver.models;

import java.io.Serializable;

import com.example.receiver.dto.RoleReceive;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="role")
public class Role implements Serializable {
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long Id;

    @Column(name="title")
    private String title;

    
    @Column(name="code", unique=true)
    private String code;

    public Role(Long id, String title, String code) {
        Id = id;
        this.title = title;
        this.code = code;
    }

    public Role(RoleReceive role){
        this.title = role.title;
        this.code = role.code;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Role() {
    }

    public Long getId() {
        return Id;
    }

    public void setId(Long Id) {
        this.Id = Id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
