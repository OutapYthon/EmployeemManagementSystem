package com.example.EmployeeManagementSystem.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.EmployeeManagementSystem.Model.Duty;

@Repository
public interface DutyRepository extends JpaRepository<Duty, Integer>{

}
