package com.rashmita.bankservice.repository;

import com.rashmita.bankservice.entity.Bank;
import com.rashmita.common.model.BankIdRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BankRepository extends JpaRepository<Bank, Long> {
    boolean existsByBankCode(String bankCode);

    Bank getByBankName(String bankName);

    Optional<Bank> getBankDetailsById(BankIdRequest bankIdRequest);
    Optional<Bank>  findById(BankIdRequest bankIdRequest);

    Optional<Bank> getBankDetailsByBankNameIgnoreCase(String bankNameRequest);

    Bank getByBankCode(String bankCode);
}
