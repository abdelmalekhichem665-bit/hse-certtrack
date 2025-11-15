package com.sonatrach.hsectrack.controllers;

import com.sonatrach.hsectrack.entities.Certificate;
import com.sonatrach.hsectrack.repositories.CertificateRepository;
import com.sonatrach.hsectrack.services.AlertService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/certificates")
public class CertificateController {

    @Autowired
    private CertificateRepository certificateRepository;

    @Autowired
    private AlertService alertService;

    // Get all certificates
    @GetMapping
    public List<Certificate> getAllCertificates() {
        return certificateRepository.findAll();
    }

    // Get a single certificate by ID
    @GetMapping("/{id}")
    public ResponseEntity<Certificate> getCertificateById(@PathVariable Long id) {
        Optional<Certificate> certificate = certificateRepository.findById(id);
        return certificate.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Create a new certificate
    @PostMapping
    public Certificate createCertificate(@RequestBody Certificate certificate) {
        // In a real system, you would validate and set the status here
        return certificateRepository.save(certificate);
    }

    // Update an existing certificate
    @PutMapping("/{id}")
    public ResponseEntity<Certificate> updateCertificate(@PathVariable Long id, @RequestBody Certificate certificateDetails) {
        return certificateRepository.findById(id)
                .map(certificate -> {
                    certificate.setEmployeeName(certificateDetails.getEmployeeName());
                    certificate.setCertificateType(certificateDetails.getCertificateType());
                    certificate.setIssueDate(certificateDetails.getIssueDate());
                    certificate.setExpiryDate(certificateDetails.getExpiryDate());
                    certificate.setTrainingProvider(certificateDetails.getTrainingProvider());
                    certificate.setStatus(certificateDetails.getStatus());
                    return ResponseEntity.ok(certificateRepository.save(certificate));
                }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Delete a certificate
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCertificate(@PathVariable Long id) {
        return certificateRepository.findById(id)
                .map(certificate -> {
                    certificateRepository.delete(certificate);
                    return ResponseEntity.ok().build();
                }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Get renewal alerts (demonstrates service usage)
    @GetMapping("/alerts/renewal")
    public List<Certificate> getRenewalAlerts() {
        List<Certificate> alerts = alertService.getRenewalAlerts();
        // Simulate sending alerts for demonstration
        alerts.forEach(alertService::sendEmailAlert);
        alerts.forEach(alertService::sendSmsAlert);
        return alerts;
    }
}
