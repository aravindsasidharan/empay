package com.mars.onboarding.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "merchant_onboarding")
public class MerchantOnboarding {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String sourceFileName;
    private String status; 
    private String failureReason; 
    private String actionCode;
    private String mid;
    private String tid;
    
   
    private String city;
    private String mcc;

    private LocalDateTime createdDate = LocalDateTime.now();
    private LocalDateTime appCreationDate;
    private LocalDateTime activationDate;
    private LocalDateTime lastUpdatedDate;

   
    
    public String getMid() { return mid; }
    public void setMid(String mid) { this.mid = mid; }

    public String getTid() { return tid; }
    public void setTid(String tid) { this.tid = tid; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getFailureReason() { return failureReason; }
    public void setFailureReason(String failureReason) { this.failureReason = failureReason; }

    public String getActionCode() { return actionCode; }
    public void setActionCode(String actionCode) { this.actionCode = actionCode; }

    public String getSourceFileName() { return sourceFileName; }
    public void setSourceFileName(String sourceFileName) { this.sourceFileName = sourceFileName; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getMcc() { return mcc; }
    public void setMcc(String mcc) { this.mcc = mcc; }
    
    public LocalDateTime getAppCreationDate() { return appCreationDate; }
    public void setAppCreationDate(LocalDateTime appCreationDate) { this.appCreationDate = appCreationDate; }

    public LocalDateTime getActivationDate() { return activationDate; }
    public void setActivationDate(LocalDateTime activationDate) { this.activationDate = activationDate; }

    public LocalDateTime getLastUpdatedDate() { return lastUpdatedDate; }
    public void setLastUpdatedDate(LocalDateTime lastUpdatedDate) { this.lastUpdatedDate = lastUpdatedDate; }
    

}