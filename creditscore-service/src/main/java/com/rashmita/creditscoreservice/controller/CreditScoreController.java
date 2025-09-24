package com.rashmita.creditscoreservice.controller;
import com.rashmita.common.exception.NotFoundException;
import com.rashmita.common.model.ServerResponse;
import com.rashmita.creditscoreservice.model.CreditScoreRequest;
import com.rashmita.creditscoreservice.service.CreditScoreService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static com.rashmita.common.constants.ApiConstants.*;

@RestController
@RequestMapping(CREDITSCORE)
@RequiredArgsConstructor
public class CreditScoreController {
    private final CreditScoreService creditScoreService;
    @GetMapping(GET+BY+ACCOUNT+NUMBER)
    public ServerResponse<?> getCreditScoreByAccountNumber(@Valid @RequestBody CreditScoreRequest creditScoreRequest) throws NotFoundException {
        return creditScoreService.getCreditScoreByAccountNumber(creditScoreRequest);
    }

}
