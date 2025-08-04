package com.example.yogi.smartApp.tenant.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class BranchAdminDto {
    @JsonProperty("tenantname")
    private String tenantName;

    @JsonProperty("tenantbranchname")
    private String branchName;

    @JsonProperty("branchAdminname")
    private String branchAdminName;

    @JsonProperty("branchAdminemail")
    private String branchAdminEmail;

    @JsonProperty("branchAdminpasswrd")
    private String branchAdminPassword;
}
