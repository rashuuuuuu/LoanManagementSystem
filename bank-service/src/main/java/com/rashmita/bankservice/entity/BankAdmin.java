package com.rashmita.bankservice.entity;
import com.rashmita.common.constants.StatusConstants;
import com.rashmita.bankservice.entity.abstractEntity.AbstractEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "bank_admin")
public class BankAdmin extends AbstractEntity {
    @Column(name = "name", nullable = false)
    private String adminName;

    @Column(name = "password")
    private String password;

    @Column(name = "gender", nullable = false)
    private String gender;

    @Column(name = "email", nullable = false)
    private String email;

    @Column(name = "mobile", nullable = false)
    private String mobile;

    @Column(name = "user_status")
    @Enumerated(EnumType.STRING)
    private StatusConstants status;

    @OneToOne
    @JoinColumn(name = "bank_id", unique = true) // ensures only 1 admin per bank
    private Bank bank;


}
