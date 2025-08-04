package com.example.yogi.smartApp.tenant;

import com.example.yogi.smartApp.tenant.entity.Tenant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.swing.text.html.Option;
import java.util.Optional;

@Repository
public interface TenantRepository extends JpaRepository<Tenant , Integer> {

    @Query(value = "SELECT * FROM tenant WHERE tenant_name = :name", nativeQuery = true)
    Optional<Tenant> findByTenantNameNative(@Param("name") String name);
}
