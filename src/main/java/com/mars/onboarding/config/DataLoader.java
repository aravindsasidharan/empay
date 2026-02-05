package com.mars.onboarding.config;

import com.mars.onboarding.entity.ActionCodeConfig;
import com.mars.onboarding.entity.MasterData;
import com.mars.onboarding.repository.ActionCodeConfigRepository;
import com.mars.onboarding.repository.MasterDataRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final ActionCodeConfigRepository actionCodeRepo;
    private final MasterDataRepository masterRepo;

    public DataLoader(ActionCodeConfigRepository actionCodeRepo, MasterDataRepository masterRepo) {
        this.actionCodeRepo = actionCodeRepo;
        this.masterRepo = masterRepo;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("--- 1. Loading Action Codes (For Integration Logic) ---");
       
        loadActionCode("I", "Merchant Boarding", true, true);
        loadActionCode("IA", "Additional TID", true, true);
        loadActionCode("M", "Modification", true, true);
        loadActionCode("AS", "Asset Swap", false, false);
        loadActionCode("ZZ", "Test Invalid", false, false); 

        System.out.println("--- 2. Loading Generic Masters (For Data Validation) ---");
       
        loadGenericMaster("CITY", "MUMBAI");
        loadGenericMaster("CITY", "DELHI");
        loadGenericMaster("MCC", "5411");
        loadGenericMaster("MCC", "5999");
        loadGenericMaster("CITY", "CHENNAI");
        loadGenericMaster("MCC", "9999");
        
        System.out.println("--- Data Loading Complete ---");
    }

  
    private void loadActionCode(String code, String desc, boolean eph, boolean tms) {
        if (actionCodeRepo.findByActionCode(code).isEmpty()) {
            ActionCodeConfig config = new ActionCodeConfig();
            config.setActionCode(code);
            config.setDescription(desc);
            config.setEphRequired(eph);
            config.setTmsRequired(tms);
            actionCodeRepo.save(config);
        }
    }


    private void loadGenericMaster(String type, String code) {
        if (!masterRepo.existsByTypeAndCode(type, code)) {
            MasterData md = new MasterData();
            md.setType(type);
            md.setCode(code);
            md.setDescription("Auto-loaded " + code);
            masterRepo.save(md);
        }
    }
}