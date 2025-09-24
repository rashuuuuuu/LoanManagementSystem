package com.rashmita.creditscoreservice.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CreditScoreResponse {
    private String accountNumber;
    private String customerNumber;
    private String mobileNumber;
    private Double oneMonthLimit;
    private Double emiMonth;
    private Double emiMaxAmount;
}
