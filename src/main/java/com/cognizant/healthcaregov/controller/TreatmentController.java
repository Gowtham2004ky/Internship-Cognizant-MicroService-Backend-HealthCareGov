package com.cognizant.healthcaregov.controller;

import com.cognizant.healthcaregov.dto.*;
import com.cognizant.healthcaregov.service.TreatmentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medical-records")
public class TreatmentController {

    private final TreatmentService treatmentService;

    public TreatmentController(TreatmentService treatmentService) {
        this.treatmentService = treatmentService;
    }

    @PostMapping("/treatment")
    public ResponseEntity<TreatmentResponse> create(@Valid @RequestBody TreatmentRequest request) {
        return new ResponseEntity<>(treatmentService.createTreatment(request), HttpStatus.CREATED);
    }

    @GetMapping("/history/{patientId}")
    public ResponseEntity<List<TreatmentResponse>> getHistory(@PathVariable Integer patientId) {
        return ResponseEntity.ok(treatmentService.getHistory(patientId));
    }

    // 1. Get Summary of Medical Record
    @GetMapping("/summary/{patientId}")
    public ResponseEntity<MedicalSummaryResponse> getSummary(@PathVariable Integer patientId) {
        // This will return patient details + latest treatment info
        return ResponseEntity.ok(treatmentService.getMedicalSummary(patientId));
    }

    // 2. Update existing Treatment
    @PutMapping("/treatment/{treatmentId}")
    public ResponseEntity<TreatmentResponse> update(
            @PathVariable Integer treatmentId,
            @Valid @RequestBody TreatmentRequest request) {
        return ResponseEntity.ok(treatmentService.updateTreatment(treatmentId, request));
    }
}