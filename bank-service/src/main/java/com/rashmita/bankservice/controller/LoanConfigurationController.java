package com.rashmita.bankservice.controller;
import com.rashmita.common.constants.ApiConstants;
import com.rashmita.common.exception.NotFoundException;
import com.rashmita.bankservice.service.LoanConfigurationService;
import com.rashmita.common.model.LoanConfigIdRequest;
import com.rashmita.common.model.LoanConfigurationRequest;
import com.rashmita.common.model.LoanUpdateRequest;
import com.rashmita.common.model.ServerResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import static com.rashmita.common.constants.ApiConstants.*;

@RestController
@RequestMapping(ApiConstants.LOANCONFIGURATION)
@PreAuthorize("hasAnyRole('LOANCONFIGMANAGER')")
@RequiredArgsConstructor
public class LoanConfigurationController {
    private final LoanConfigurationService loanConfigurationService;
    @PostMapping(CREATE)
    public ServerResponse<?> createLoanConfig(@Valid @RequestBody LoanConfigurationRequest loanConfigurationRequest) {
        return loanConfigurationService.createLoanConfig(loanConfigurationRequest);
    }
    @PostMapping(UPDATE)
    public ServerResponse<?> updateCustomer(@Valid @RequestBody LoanUpdateRequest loanUpdateRequest) {
        return loanConfigurationService.updateLoanConfig(loanUpdateRequest);
    }

    @PostMapping(DELETE)
    public ServerResponse<?> deleteCustomer(@Valid @RequestBody LoanConfigIdRequest loanConfigIdRequest) {
        return loanConfigurationService.deleteLoanConfig(loanConfigIdRequest);
    }

    @GetMapping(GET+BY+ID)
    public ServerResponse<?> getCustomerById(@Valid @RequestParam LoanConfigIdRequest loanConfigIdRequest) throws NotFoundException {
        return loanConfigurationService.getLoanConfigById(loanConfigIdRequest);
    }
    //to do get all configuration api

}
