package com.rashmita.bankservice.repository;


import com.rashmita.bankservice.entity.BankAdmin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BankAdminRepository extends JpaRepository<BankAdmin, Long> {

}
