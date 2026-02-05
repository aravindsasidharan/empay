package com.mars.onboarding.repository;
import com.mars.onboarding.entity.MasterData;
import org.springframework.data.jpa.repository.JpaRepository;
public interface MasterDataRepository extends JpaRepository<MasterData, Long> {
    boolean existsByTypeAndCode(String type, String code);
}