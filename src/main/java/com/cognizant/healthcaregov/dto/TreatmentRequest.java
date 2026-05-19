package com.cognizant.healthcaregov.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class TreatmentRequest {
    @NotNull(message = "Patient ID is required")
    private Integer patientId;
    @NotNull(message = "Doctor ID is required")
    private Integer doctorId;
    @NotBlank(message = "Diagnosis is required")
    private String diagnosis;
    private String prescription;
    private String treatmentNotes;
    private String status;

    // Getters and Setters
    public Integer getPatientId() { return patientId; }
    public void setPatientId(Integer patientId) { this.patientId = patientId; }
    public Integer getDoctorId() { return doctorId; }
    public void setDoctorId(Integer doctorId) { this.doctorId = doctorId; }
    public String getDiagnosis() { return diagnosis; }
    public void setDiagnosis(String diagnosis) { this.diagnosis = diagnosis; }
    public String getPrescription() { return prescription; }
    public void setPrescription(String prescription) { this.prescription = prescription; }
    public String getTreatmentNotes() { return treatmentNotes; }
    public void setTreatmentNotes(String treatmentNotes) { this.treatmentNotes = treatmentNotes; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}