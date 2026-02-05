package com.mars.onboarding.service;

import com.mars.onboarding.entity.ActionCodeConfig;
import com.mars.onboarding.entity.MerchantOnboarding;
import com.mars.onboarding.repository.ActionCodeConfigRepository;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class IntegrationService {

    private final ActionCodeConfigRepository actionCodeRepo;

   
    public IntegrationService(ActionCodeConfigRepository actionCodeRepo) {
        this.actionCodeRepo = actionCodeRepo;
    }

    public void triggerDownstream(MerchantOnboarding merchant) {
        String code = merchant.getActionCode();
        
 
        Optional<ActionCodeConfig> configOpt = actionCodeRepo.findByActionCode(code);

        if (configOpt.isPresent()) {
            ActionCodeConfig config = configOpt.get();

          
            if (config.isEphRequired()) {
                callApi("EPH", merchant);
            }
            
            if (config.isTmsRequired()) {
                callApi("TMS", merchant);
            }
        } else {
            System.err.println("Warning: No Integration Rule found for Action Code: " + code);
        }
    }

    private void callApi(String system, MerchantOnboarding data) {
        
        System.out.println(">>> MOCK API CALL | System: " + system + " | MID: " + data.getMid() + " | Action: " + data.getActionCode());
       
    }
}