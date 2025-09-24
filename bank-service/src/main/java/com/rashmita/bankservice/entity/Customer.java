package com.rashmita.bankservice.entity;
import com.rashmita.bankservice.security.entities.RoleEnum;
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
@Table(name = "customer")
public class Customer extends AbstractEntity {
    @Column(name="code",nullable = false)
    private String code;

    @Column(name = "firstname", nullable = false)
    private String firstName;

    @Column(name = "lastname", nullable = false)
    private String lastName;

    @Column(name = "username", nullable = false)
    private String username;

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

    @Column(name = "customer_status")
    @Enumerated(EnumType.STRING)
    private StatusConstants status;

    @Column(name="user_role")
    @Enumerated(EnumType.STRING)
    private RoleEnum role;
}
