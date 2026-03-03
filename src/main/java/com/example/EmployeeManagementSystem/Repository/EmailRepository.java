package com.example.EmployeeManagementSystem.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.EmployeeManagementSystem.Model.Email;

@Repository
public interface EmailRepository extends JpaRepository<Email, Integer>{

}
