package com.example.EmployeeManagementSystem.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.EmployeeManagementSystem.Model.Admin;

@Repository
public interface AdminRepository extends JpaRepository<Admin, Integer> {

}
