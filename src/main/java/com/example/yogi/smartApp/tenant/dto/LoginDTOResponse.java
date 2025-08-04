package com.example.yogi.smartApp.tenant.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class LoginDTOResponse {
    private Integer id;
    private String email;
    private String name;
    private String role;
    private Integer tenantId;
    private Integer branchId;
//    private String token;
}
