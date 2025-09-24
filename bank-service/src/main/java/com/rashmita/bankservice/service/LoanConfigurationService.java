package com.rashmita.bankservice.service;

import com.rashmita.common.exception.NotFoundException;
import com.rashmita.common.model.LoanConfigIdRequest;
import com.rashmita.common.model.LoanConfigurationRequest;
import com.rashmita.common.model.LoanUpdateRequest;
import com.rashmita.common.model.ServerResponse;

public interface LoanConfigurationService {
    ServerResponse createLoanConfig(LoanConfigurationRequest loanConfigurationRequest);
    ServerResponse updateLoanConfig(LoanUpdateRequest loanUpdateRequest);
    ServerResponse deleteLoanConfig(LoanConfigIdRequest loanIdRequest);
    ServerResponse getLoanConfigById(LoanConfigIdRequest loanIdRequest) throws NotFoundException;

}
