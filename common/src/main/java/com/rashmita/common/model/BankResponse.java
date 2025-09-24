package com.rashmita.common.model;

import com.rashmita.common.constants.StatusConstants;
import lombok.*;
@Getter
@Setter
@NoArgsConstructor
public class BankResponse {
    private StatusConstants status;
    private String bankName;
    private String address;
    private String establishedDate;

}
