//package com.rashmita.bankservice.entity;
//import com.rashmita.bankservice.entity.abstractEntity.AbstractEntity;
//import com.rashmita.bankservice.security.entities.Role;
//import jakarta.persistence.*;
//import lombok.AllArgsConstructor;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//
//import java.util.Date;
//
//@Entity
//@Data
//@AllArgsConstructor
//@NoArgsConstructor
//@Table(name = "super_admin")
//public class SuperAdmin extends AbstractEntity {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY) // Numeric auto-increment ID
//    @Column(nullable = false)
//    private Integer id;
//
//    @Column(name = "username", nullable = false)
//    private String username;
//
//    @Column(name = "password", nullable = false)
//    private String password;
//
//    @Column(name = "fullname", nullable = false)
//    private String fullname;
//
//    @Column(name = "email", nullable = false)
//    private String email;
//
//    @Column(name = "created_date", nullable = false)
//    @Temporal(TemporalType.TIMESTAMP)
//    private Date createdDate;
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "role_id", referencedColumnName = "id") // FK to Role.id
//    private Role role;
//
//    @ManyToOne(optional = false)
//    @JoinColumn(name = "status_id", referencedColumnName = "id") // FK to UserStatus.id
//    private UserStatus status;
//}
