package com.cognizant.healthcaregov.dto;

import lombok.Data;

@Data
public class MedicalSummaryResponse {
    private String patientName;
    private String patientStatus;
    private Integer totalTreatments;
    private String currentDiagnosis;
    private String currentPrescription;
    private String lastVisitDate;

    // Getters and Setters
}