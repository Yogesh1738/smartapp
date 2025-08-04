package com.example.yogi.smartApp.tenant;

import com.example.yogi.smartApp.tenant.dto.BranchAdminDto;
import com.example.yogi.smartApp.tenant.dto.LoginDTO;
import com.example.yogi.smartApp.tenant.entity.Branch;
import com.example.yogi.smartApp.tenant.entity.Tenant;
import com.example.yogi.smartApp.tenant.entity.User;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.Optional;

@Service
public class TenantService {
    @Autowired
    TenantRepository tenantRepository;
    @Autowired
    BranchRepository branchRepository;

    @Autowired
    UserRepository userRepository;

    public String registerTenantWithBranchAdmin(BranchAdminDto dto) {

        Tenant tenant = tenantRepository.findByTenantNameNative(dto.getTenantName())
                .orElseGet(() -> {
                    Tenant newTenant = new Tenant();
                    newTenant.setTenantName(dto.getTenantName());
                    newTenant.setCreatedAt(LocalDate.now()); // Example timestamp
                    return tenantRepository.save(newTenant);
                });

        Branch branch = branchRepository.findByTenantId(tenant.getTenantId())
                .orElseGet(() -> {
                    Branch newBranch = new Branch();
                    newBranch.setBranchName(dto.getBranchName());
                    newBranch.setTenant(tenant);
                    return branchRepository.save(newBranch);
                });

        // Delete existing admin if present
        userRepository.deleteExistingBranchAdmin(branch.getBranchId(), tenant.getTenantId());

        // Insert new user
        User newUser = new User();
        newUser.setUserName(dto.getBranchAdminName());
        newUser.setUserEmail(dto.getBranchAdminEmail());
        newUser.setUserPassword(dto.getBranchAdminPassword());
        newUser.setRole(Role.BRANCH_ADMIN);
        newUser.setBranch(branch);
        userRepository.save(newUser);
        return "ok";
    }


}
