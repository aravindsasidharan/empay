package com.mars.onboarding.repository;
import com.mars.onboarding.entity.MerchantOnboarding;
import org.springframework.data.jpa.repository.JpaRepository;
public interface MerchantRepository extends JpaRepository<MerchantOnboarding, Long> {
	boolean existsByMidAndTid(String mid, String tid);
}