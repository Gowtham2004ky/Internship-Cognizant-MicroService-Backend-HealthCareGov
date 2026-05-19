package com.cognizant.healthcaregov.service;

import com.cognizant.healthcaregov.dao.*;
import com.cognizant.healthcaregov.dto.*;
import com.cognizant.healthcaregov.entity.*;
import com.cognizant.healthcaregov.exception.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TreatmentService {
    private static final Logger log = LoggerFactory.getLogger(TreatmentService.class);

    private final TreatmentRepository treatmentRepository;
    private final MedicalRecordRepository medicalRecordRepository;
    private final PatientRepository patientRepository;
    private final UserRepository userRepository;

    public TreatmentService(TreatmentRepository t, MedicalRecordRepository m,
                            PatientRepository p, UserRepository u) {
        this.treatmentRepository = t;
        this.medicalRecordRepository = m;
        this.patientRepository = p;
        this.userRepository = u;
    }

    @Transactional
    public TreatmentResponse createTreatment(TreatmentRequest req) {
        Patient patient = patientRepository.findById(req.getPatientId())
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found"));
        User doctor = userRepository.findById(req.getDoctorId())
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found"));

        Treatment t = new Treatment();
        t.setPatient(patient);
        t.setDoctor(doctor);
        t.setDiagnosis(req.getDiagnosis());
        t.setPrescription(req.getPrescription());
        t.setStatus(req.getStatus());
        Treatment saved = treatmentRepository.save(t);

        // Shadow update to MedicalRecord table
        MedicalRecord record = new MedicalRecord();
        record.setPatId(patient.getPatientID());
        record.setDiagnosis(saved.getDiagnosis());
        record.setStatus(saved.getStatus());
        medicalRecordRepository.save(record);

        return toResponse(saved);
    }
    // 1. Get Medical Summary
    public MedicalSummaryResponse getMedicalSummary(Integer patientId) {
        // Fetch patient details
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        // Fetch all treatments for this patient
        List<Treatment> treatments = treatmentRepository.findByPatient_PatientID(patientId);

        // Create the summary DTO
        MedicalSummaryResponse summary = new MedicalSummaryResponse();
        summary.setPatientName(patient.getName());
        summary.setPatientStatus(patient.getStatus());
        summary.setTotalTreatments(treatments.size());

        // If there are treatments, grab the latest one as the "Current Diagnosis"
        if (!treatments.isEmpty()) {
            Treatment latest = treatments.get(treatments.size() - 1);
            summary.setCurrentDiagnosis(latest.getDiagnosis());
            summary.setCurrentPrescription(latest.getPrescription());

            // Convert LocalDate to String
            summary.setLastVisitDate(latest.getDate().toString());
        }

        return summary;
    }

    // 2. Update Treatment
    @Transactional
    public TreatmentResponse updateTreatment(Integer treatmentId, TreatmentRequest request) {
        // Find the specific treatment record
        Treatment treatment = treatmentRepository.findById(treatmentId)
                .orElseThrow(() -> new RuntimeException("Treatment record not found"));

        // Update only the clinical fields
        treatment.setDiagnosis(request.getDiagnosis());
        treatment.setPrescription(request.getPrescription());
        treatment.setStatus(request.getStatus());

        // Save and map back to Response DTO
        Treatment updatedTreatment = treatmentRepository.save(treatment);
        return toResponse(updatedTreatment); // Assuming you have a toResponse helper method
    }
    @Transactional(readOnly = true)
    public List<TreatmentResponse> getHistory(Integer patientId) {
        return treatmentRepository.findByPatient_PatientID(patientId).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    private TreatmentResponse toResponse(Treatment t) {
        return new TreatmentResponse(t.getTreatmentID(), t.getPatient().getPatientID(),
                t.getPatient().getName(), t.getDoctor().getUserID(), t.getDoctor().getName(),
                t.getDiagnosis(), t.getPrescription(), t.getTreatmentNotes(), t.getDate(), t.getStatus());
    }
}