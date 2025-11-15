package com.sonatrach.hsectrack.services;

import com.sonatrach.hsectrack.entities.Certificate;
import com.sonatrach.hsectrack.repositories.CertificateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class AlertService {

    @Autowired
    private CertificateRepository certificateRepository;

    /**
     * Finds certificates that are due for renewal (e.g., expiring in the next 30 days)
     * @return List of certificates
     */
    public List<Certificate> getRenewalAlerts() {
        LocalDate today = LocalDate.now();
        LocalDate thirtyDaysFromNow = today.plusDays(30);
        return certificateRepository.findByExpiryDateBetween(today, thirtyDaysFromNow);
    }

    /**
     * Simulates sending an email alert (placeholder for actual implementation)
     * @param certificate The certificate triggering the alert
     */
    public void sendEmailAlert(Certificate certificate) {
        System.out.println("--- EMAIL ALERT ---");
        System.out.println("To: " + certificate.getEmployeeName() + " Manager");
        System.out.println("Subject: Certificate Renewal Required - " + certificate.getCertificateType());
        System.out.println("Details: Certificate expires on " + certificate.getExpiryDate());
        System.out.println("-------------------");
        // In a real application, use JavaMailSender here
    }

    /**
     * Simulates sending an SMS alert (placeholder for actual implementation)
     * @param certificate The certificate triggering the alert
     */
    public void sendSmsAlert(Certificate certificate) {
        System.out.println("--- SMS ALERT (Urgent) ---");
        System.out.println("Employee: " + certificate.getEmployeeName());
        System.out.println("Message: URGENT: " + certificate.getCertificateType() + " expires on " + certificate.getExpiryDate());
        System.out.println("--------------------------");
        // In a real application, use an SMS gateway API here
    }
}
