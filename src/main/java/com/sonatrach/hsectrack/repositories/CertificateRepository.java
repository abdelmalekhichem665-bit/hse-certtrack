package com.sonatrach.hsectrack.repositories;

import com.sonatrach.hsectrack.entities.Certificate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface CertificateRepository extends JpaRepository<Certificate, Long> {

    // Find certificates expiring within a specific date range (for alerts)
    List<Certificate> findByExpiryDateBetween(LocalDate startDate, LocalDate endDate);

    // Find certificates by employee name
    List<Certificate> findByEmployeeNameContainingIgnoreCase(String employeeName);
}
