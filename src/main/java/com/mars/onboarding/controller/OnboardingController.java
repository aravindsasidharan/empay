package com.mars.onboarding.controller;

import com.mars.onboarding.service.OnboardingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/onboarding")
public class OnboardingController {

    @Autowired
    private OnboardingService onboardingService;
    
    @Value("${app.sftp.output-dir}")
    private String outputDir;

  
    @PostMapping("/upload")
    public ResponseEntity<String> manualUpload(@RequestParam("file") MultipartFile file) {
    
        if (file.isEmpty()) {
            return ResponseEntity.badRequest().body("File is empty");
        }

        try {
         
            onboardingService.processFile(file.getInputStream(), file.getOriginalFilename(), outputDir);
            
            return ResponseEntity.ok("File processed successfully. Please check the output folder for the Response File.");
        } catch (IllegalArgumentException e) {
   
            return ResponseEntity.badRequest().body("Validation Error: " + e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                 .body("Error processing file: " + e.getMessage());
        }
    }
}