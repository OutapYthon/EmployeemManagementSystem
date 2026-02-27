package com.example.EmployeeManagementSystem.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.EmployeeManagementSystem.Model.Manager;

@Repository
public interface ManagerRepository extends JpaRepository<Manager, Long> {

}
