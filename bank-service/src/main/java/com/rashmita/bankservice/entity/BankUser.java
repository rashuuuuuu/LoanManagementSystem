package com.rashmita.bankservice.entity;
import com.rashmita.bankservice.security.entities.Role;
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
@Table(name = "bank_user")
public class BankUser extends AbstractEntity {

    @Column(name="code",nullable = false)
    private String code;

    @Column(name = "firstname", nullable = false)
    private String firstName;

    @Column(name = "lastname", nullable = false)
    private String lastName;

    @Column(name = "password", nullable = false)
    private String password;

    @Column(name = "email", nullable = false)
    private String email;

    @Column(name = "mobile", nullable = false)
    private String mobile;

    @Column(name = "is_active")
    private boolean isActive;

    @Column(name="gender",nullable = false)
    private String gender;

    @Column(name = "user_status")
    @Enumerated(EnumType.STRING)
    private StatusConstants status;

    @ManyToOne(optional = false)
    @JoinColumn(name = "role_id", referencedColumnName = "id", nullable = false)
    private Role role;

}
