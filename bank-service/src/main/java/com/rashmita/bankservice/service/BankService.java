package com.rashmita.bankservice.service;
import com.rashmita.common.exception.NotFoundException;
import com.rashmita.common.model.*;
import org.springframework.data.domain.Pageable;

public interface BankService {
    ServerResponse createBank(BankRequest bankRequestDto);
    ServerResponse updateBank(BankUpdateRequest bankUpdateRequest);
    ServerResponse deleteBank(BankIdRequest bankIdRequest);
    ServerResponse getBankById(BankIdRequest bankIdRequest) throws NotFoundException;
    ServerResponse getAllBanks(Pageable pageable);
    ServerResponse getByBankName(BankNameRequest bankName) throws NotFoundException;
}
