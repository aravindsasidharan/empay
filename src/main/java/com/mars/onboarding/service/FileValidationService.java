package com.mars.onboarding.service;

import com.mars.onboarding.repository.ActionCodeConfigRepository;
import com.mars.onboarding.repository.MasterDataRepository;
import com.mars.onboarding.repository.MerchantRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

@Service
public class FileValidationService {

    private final MerchantRepository merchantRepo;
    private final MasterDataRepository masterRepo;
    private final ActionCodeConfigRepository actionCodeRepo;


    private static final Pattern FILE_NAME_PATTERN = 
        Pattern.compile("^AXISHI\\d{8}IC REQUEST.*\\.csv$", Pattern.CASE_INSENSITIVE);

    public FileValidationService(MerchantRepository merchantRepo, 
                                 MasterDataRepository masterRepo,
                                 ActionCodeConfigRepository actionCodeRepo) {
        this.merchantRepo = merchantRepo;
        this.masterRepo = masterRepo;
        this.actionCodeRepo = actionCodeRepo;
    }

    public boolean isValidFileName(String fileName) {
        if (fileName == null) return false;
        return FILE_NAME_PATTERN.matcher(fileName).matches();
    }

    
    public List<String> validateRecord(String mid, String tid, String actionCode, 
                                       String city, String mcc) {
        List<String> errors = new ArrayList<>();


        if (isEmpty(mid)) errors.add("MID is Mandatory");
        if (isEmpty(tid)) errors.add("TID is Mandatory");
        if (isEmpty(actionCode)) errors.add("Action Code is Mandatory");

       
        if (!errors.isEmpty()) return errors;

        
        if (!mid.startsWith("01WZ")) {
            errors.add("MID must start with 01WZ");
        }
        if (!tid.startsWith("WZ")) {
            errors.add("TID must start with WZ");
        }


        if (merchantRepo.existsByMidAndTid(mid, tid)) {
            errors.add("Duplicate MID & TID combination");
        }

     
        

        if (actionCodeRepo.findByActionCode(actionCode).isEmpty()) {
            errors.add("Action Code does not present in Master");
        }

   
        if (!isEmpty(city) && !masterRepo.existsByTypeAndCode("CITY", city)) {
            errors.add("City does not present in Master");
        }
        
        if (!isEmpty(mcc) && !masterRepo.existsByTypeAndCode("MCC", mcc)) {
            errors.add("MCC does not present in Master");
        }

        return errors;
    }

    private boolean isEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }
}