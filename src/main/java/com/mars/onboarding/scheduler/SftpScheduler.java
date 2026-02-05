package com.mars.onboarding.scheduler;

import com.mars.onboarding.service.OnboardingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import java.io.*;
import java.nio.file.*;

@Component
public class SftpScheduler {
    @Value("${app.sftp.input-dir}") private String inputDir;
    @Value("${app.sftp.output-dir}") private String outputDir;
    @Value("${app.sftp.processed-dir}") private String processedDir;
    @Autowired private OnboardingService onboardingService;

    @Scheduled(fixedRateString = "${app.scheduler.rate}")
    public void processSftpFiles() {
        File folder = new File(inputDir);
        File[] files = folder.listFiles((dir, name) -> name.toLowerCase().endsWith(".csv"));
        if (files == null) return;

        for (File file : files) {
            try (FileInputStream fis = new FileInputStream(file)) {
                onboardingService.processFile(fis, file.getName(), outputDir);
                Files.move(file.toPath(), Paths.get(processedDir, file.getName()), StandardCopyOption.REPLACE_EXISTING);
                System.out.println("Processed: " + file.getName());
            } catch (Exception e) {
                System.err.println("Error processing " + file.getName() + ": " + e.getMessage());
            }
        }
    }
}