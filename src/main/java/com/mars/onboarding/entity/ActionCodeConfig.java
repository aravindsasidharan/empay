package com.mars.onboarding.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "action_code_config")
public class ActionCodeConfig {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    
    @Column(unique = true, nullable = false)
    private String actionCode; 

    private String description; 

    
    private boolean ephRequired; 
    private boolean tmsRequired; 

 
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getActionCode() { return actionCode; }
    public void setActionCode(String actionCode) { this.actionCode = actionCode; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

  
    public boolean isEphRequired() { return ephRequired; }
    public void setEphRequired(boolean ephRequired) { this.ephRequired = ephRequired; }

    public boolean isTmsRequired() { return tmsRequired; }
    public void setTmsRequired(boolean tmsRequired) { this.tmsRequired = tmsRequired; }
}