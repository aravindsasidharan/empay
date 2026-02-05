package com.mars.onboarding.repository;

import com.mars.onboarding.entity.ActionCodeConfig;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ActionCodeConfigRepository extends JpaRepository<ActionCodeConfig, Long> {
    
    Optional<ActionCodeConfig> findByActionCode(String actionCode);
}