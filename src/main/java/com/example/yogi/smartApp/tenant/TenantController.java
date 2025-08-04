package com.example.yogi.smartApp.tenant;

import com.example.yogi.smartApp.tenant.dto.BranchAdminDto;
import com.example.yogi.smartApp.tenant.dto.LoginDTO;
import com.example.yogi.smartApp.tenant.dto.LoginDTOResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin("http://localhost:5173")
public class TenantController {
    @Autowired
    TenantService tenantService;



    @PostMapping("register")
    public  String fun(@RequestBody BranchAdminDto dto)
    {
        return tenantService.registerTenantWithBranchAdmin(dto);
    }

    @PostMapping("login")
    public ResponseEntity<?> login(@RequestBody LoginDTO dto)
    {
        LoginDTOResponse response = new LoginDTOResponse();
        response.setId(2);
        response.setName("yogesh");
        response.setEmail("yogeshrajoria1619@gmail.com");
        response.setBranchId(23);
        response.setTenantId(25);
        response.setRole("super_admin");
        return new ResponseEntity<>(response, HttpStatus.OK);
    }


}
