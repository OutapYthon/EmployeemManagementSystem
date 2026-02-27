package com.example.EmployeeManagementSystem.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.EmployeeManagementSystem.Model.Employee;


@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long>{
    // search funcitonality
    public List<Employee> findByNameContainingIgnoreCase(String name);
}
