package com.rashmita.bankservice.security.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum RoleEnum {
    SUPERADMIN,
    BANKADMIN,
    LOANCONFIGMANAGER,
    USER,
    FINANCEMANAGER,
    CUSTOMERMANAGER

}