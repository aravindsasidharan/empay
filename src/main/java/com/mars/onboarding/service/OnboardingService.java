package com.mars.onboarding.service;

import com.mars.onboarding.entity.MerchantOnboarding;
import com.mars.onboarding.repository.MerchantRepository;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.springframework.stereotype.Service;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class OnboardingService {

    private final MerchantRepository repository;
    private final FileValidationService validationService;
    private final ExcelResponseService excelService;
    private final IntegrationService integrationService; 

   
    public OnboardingService(MerchantRepository repository, 
                             FileValidationService validationService,
                             ExcelResponseService excelService,
                             IntegrationService integrationService) {
        this.repository = repository;
        this.validationService = validationService;
        this.excelService = excelService;
        this.integrationService = integrationService;
    }

    public void processFile(InputStream inputStream, String fileName, String outputDir) throws IOException {
 
        if (!validationService.isValidFileName(fileName)) {
            throw new IllegalArgumentException("Invalid File Name: " + fileName);
        }

        List<MerchantOnboarding> processedRecords = new ArrayList<>();

      
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
             CSVParser parser = new CSVParser(reader, CSVFormat.DEFAULT.withFirstRecordAsHeader().withIgnoreHeaderCase().withTrim())) {

            for (CSVRecord record : parser) {
                MerchantOnboarding merchant = new MerchantOnboarding();
                
               
                String mid = record.isMapped("MID") ? record.get("MID") : null;
                String tid = record.isMapped("TID") ? record.get("TID") : null;
                String actionCode = record.isMapped("ActionCode") ? record.get("ActionCode") : null;
                String city = record.isMapped("City") ? record.get("City") : null;
                String mcc = record.isMapped("MCC") ? record.get("MCC") : null;

               
                merchant.setSourceFileName(fileName);
                merchant.setMid(mid);
                merchant.setTid(tid);
                merchant.setActionCode(actionCode);
                merchant.setCity(city);
                merchant.setMcc(mcc);
                merchant.setAppCreationDate(LocalDateTime.now());
                merchant.setActivationDate(LocalDateTime.now());
                merchant.setLastUpdatedDate(LocalDateTime.now());

             
                List<String> errors = validationService.validateRecord(mid, tid, actionCode, city, mcc);

                if (errors.isEmpty()) {
                    merchant.setStatus("SUCCESS");
                    integrationService.triggerDownstream(merchant);
                } else {
                    merchant.setStatus("FAILED");
                    merchant.setFailureReason(String.join(", ", errors)); 
                }
              
                processedRecords.add(repository.save(merchant));
            }
            
           
            excelService.generateResponseFile(processedRecords, outputDir, fileName);

        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Error processing file: " + e.getMessage());
        }
    }
}