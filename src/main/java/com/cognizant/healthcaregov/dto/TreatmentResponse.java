package com.cognizant.healthcaregov.dto;

import java.time.LocalDate; // Changed from LocalDateTime

public class TreatmentResponse {
    private Integer treatmentId;
    private Integer patientId;
    private String patientName;
    private Integer doctorId;
    private String doctorName;
    private String diagnosis;
    private String prescription;
    private String notes;
    private LocalDate date; // Changed to match Entity
    private String status;

    public TreatmentResponse(Integer treatmentId, Integer patientId, String patientName, Integer doctorId,
                             String doctorName, String diagnosis, String prescription, String notes,
                             LocalDate date, String status) { // Constructor parameter updated
        this.treatmentId = treatmentId;
        this.patientId = patientId;
        this.patientName = patientName;
        this.doctorId = doctorId;
        this.doctorName = doctorName;
        this.diagnosis = diagnosis;
        this.prescription = prescription;
        this.notes = notes;
        this.date = date;
        this.status = status;
    }

    // --- All Getters (Manual generation to avoid Lombok errors) ---
    public Integer getTreatmentId() { return treatmentId; }
    public Integer getPatientId() { return patientId; }
    public String getPatientName() { return patientName; }
    public Integer getDoctorId() { return doctorId; }
    public String getDoctorName() { return doctorName; }
    public String getDiagnosis() { return diagnosis; }
    public String getPrescription() { return prescription; }
    public String getNotes() { return notes; }
    public LocalDate getDate() { return date; }
    public String getStatus() { return status; }
}