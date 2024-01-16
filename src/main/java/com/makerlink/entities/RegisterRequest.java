package com.makerlink.entities;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {

    private  String firstName;
    private String lastName;
    private  String email;
    private  String password;
    private  String address;
    private Integer phoneNumber;
    private  Integer codepostal;
}
