package com.rashmita.bankservice.repository;

import com.rashmita.bankservice.entity.LoanConfiguration;
import com.rashmita.common.model.LoanConfigIdRequest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoanConfigurationRepository extends JpaRepository<LoanConfiguration, Long>{

    LoanConfiguration  getLoanConfigurationById(LoanConfigIdRequest loanConfigIdRequest);
}
