package com.re.session18_bai1.model.dto.request;

import lombok.Data;

@Data
public class RegisterRequest {

    private String phone;
    private String email;
    private String password;
}