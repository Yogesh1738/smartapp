package com.example.yogi.smartApp.tenant;

import com.example.yogi.smartApp.tenant.entity.Branch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BranchRepository extends JpaRepository<Branch, Integer> {
    @Query(value = "SELECT * FROM branch WHERE tenant_id = :tenantId LIMIT 1", nativeQuery = true)
    Optional<Branch> findByTenantId(@Param("tenantId") Integer tenantId);

}
