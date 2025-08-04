package com.example.yogi.smartApp.tenant;

import com.example.yogi.smartApp.tenant.entity.User;
import jakarta.transaction.Transactional;
import org.hibernate.type.descriptor.converter.spi.JpaAttributeConverter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

    @Modifying
    @Transactional
    @Query(value = """
    DELETE FROM users u
    USING branch b
    WHERE u.branch_id = b.branch_id
      AND b.tenant_id = :tenantId
      AND u.branch_id = :branchId
      AND u.role = 'BRANCH_ADMIN'
""", nativeQuery = true)
    void deleteExistingBranchAdmin(@Param("tenantId") Integer tenantId, @Param("branchId") Integer branchId);



}
