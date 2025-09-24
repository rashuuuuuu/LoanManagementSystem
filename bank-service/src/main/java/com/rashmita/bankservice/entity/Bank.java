package com.rashmita.bankservice.entity;
import com.rashmita.common.constants.StatusConstants;
import com.rashmita.bankservice.entity.abstractEntity.AbstractEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Date;
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name="bank")
public class Bank extends AbstractEntity {

    @Column(name = "code", nullable = false)
    private String code;

    @Column(name="bank_code",nullable=false)
    private String bankCode;

    @Column(name = "name", nullable = false)
    private String bankName;

    @Column(name = "address", nullable = false)
    private String bankAddress;

    @Column(name = "established_date", nullable = false)
    private Date establishedDate;

    @Column(name = "is_active")
    private boolean isActive;

    @OneToOne(mappedBy = "bank", cascade = CascadeType.ALL)
    private BankAdmin bankAdmin;

    @Column(name = "bank_status")
    @Enumerated(EnumType.STRING)
    private StatusConstants status;

}
