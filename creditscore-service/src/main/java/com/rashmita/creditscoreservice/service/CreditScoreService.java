package com.rashmita.creditscoreservice.service;

import com.rashmita.common.exception.NotFoundException;
import com.rashmita.common.model.ServerResponse;
import com.rashmita.creditscoreservice.model.CreditScoreRequest;

public interface CreditScoreService {
    ServerResponse getCreditScoreByAccountNumber(CreditScoreRequest creditScoreRequest) throws NotFoundException;
//    ServerResponse getAllBanks(Pageable pageable);
}
