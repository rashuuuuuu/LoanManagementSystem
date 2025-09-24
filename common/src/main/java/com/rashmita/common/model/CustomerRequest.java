package com.rashmita.common.model;

import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class CustomerRequest {
    private String email;
    private String password;
    private String mobile;
    private String firstName;
    private String lastName;
    private String gender;
    private String userName;
}
