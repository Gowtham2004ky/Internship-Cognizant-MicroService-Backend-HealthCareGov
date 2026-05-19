package com.cognizant.healthcaregov.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "medical_record")
public class MedicalRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer recordID;

    private Integer patId;
    private String diagnosis;
    private String status;

    // 1. Manual No-Args Constructor
    public MedicalRecord() {}

    // 2. Manual Getter and Setter for patId
    public Integer getPatId() {
        return patId;
    }

    public void setPatId(Integer patId) {
        this.patId = patId;
    }

    // 3. Manual Getter and Setter for diagnosis
    public String getDiagnosis() {
        return diagnosis;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }

    // 4. Manual Getter and Setter for status
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // 5. Getter and Setter for recordID
    public Integer getRecordID() {
        return recordID;
    }

    public void setRecordID(Integer recordID) {
        this.recordID = recordID;
    }
}