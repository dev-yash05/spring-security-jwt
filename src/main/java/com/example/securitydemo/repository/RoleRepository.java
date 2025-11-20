package com.example.securitydemo.repository;

import com.example.securitydemo.model.Role;
import com.example.securitydemo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Role findByName(String name);
}