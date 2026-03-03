package com.example.EmployeeManagementSystem.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.EmployeeManagementSystem.Model.ResetToken;

@Repository
public interface ResetTokenRepository extends JpaRepository<ResetToken, Long>{


    @Query("select r from ResetToken r where r.token=?1")
    public Optional<ResetToken> findByToken(String token);
    public Optional<ResetToken> findByEmail(String email);
    public void deleteByToken(String token);
    
}
