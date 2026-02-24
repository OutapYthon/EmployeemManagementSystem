package com.example.EmployeeManagementSystem.Model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="leave_table")
public class Leave {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int id;
    @Column(nullable=false)
    private LocalDate starDate;
    @Column(nullable=false)
    private LocalDate endDate;
    @Column(nullable=false)
    private String reason;
    @Column(nullable=false)
    private String status;




    @ManyToOne
    @JoinColumn(name="emp_id")
    private Employee employee;




    public int getId() {
        return id;
    }




    public void setId(int id) {
        this.id = id;
    }




    public LocalDate getStarDate() {
        return starDate;
    }




    public void setStarDate(LocalDate starDate) {
        this.starDate = starDate;
    }




    public LocalDate getEndDate() {
        return endDate;
    }




    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }




    public String getReason() {
        return reason;
    }




    public void setReason(String reason) {
        this.reason = reason;
    }




    public String getStatus() {
        return status;
    }




    public void setStatus(String status) {
        this.status = status;
    }




    public Employee getEmployee() {
        return employee;
    }




    public void setEmployee(Employee employee) {
        this.employee = employee;
    }




    @Override
    public String toString() {
        return "Leave [id=" + id + ", starDate=" + starDate + ", endDate=" + endDate + ", reason=" + reason
                + ", status=" + status + ", employee=" + employee + "]";
    }

    

}
