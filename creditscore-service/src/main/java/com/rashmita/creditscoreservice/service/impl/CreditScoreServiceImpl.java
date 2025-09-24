package com.rashmita.creditscoreservice.service.impl;

import com.rashmita.common.exception.NotFoundException;
import com.rashmita.common.model.ResponseUtility;
import com.rashmita.common.model.ServerResponse;
import com.rashmita.creditscoreservice.mapper.CreditScoreMapper;
import com.rashmita.creditscoreservice.model.CreditScoreRequest;
import com.rashmita.creditscoreservice.service.CreditScoreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service

public class CreditScoreServiceImpl implements CreditScoreService {
    @Autowired
    private final CreditScoreMapper creditScoreMapper;

    public CreditScoreServiceImpl(CreditScoreMapper creditScoreMapper) {
        this.creditScoreMapper = creditScoreMapper;
    }

    @Override
    public ServerResponse getCreditScoreByAccountNumber(CreditScoreRequest creditScoreRequest) throws NotFoundException {
        return ResponseUtility.getSuccessfulServerResponse(
                creditScoreMapper.getByCustomerNumber(creditScoreRequest),
                "Presenting Credit  Score"
        );
    }
}
