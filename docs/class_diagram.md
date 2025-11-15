# مخطط الفئات (Class Diagram) لنظام HSE-CertTrack

يوضح هذا المخطط الهيكل الثابت للمشروع والعلاقات بين المكونات الرئيسية (الكيانات، المستودعات، الخدمات، والمتحكمات).

```mermaid
classDiagram
    direction LR

    class HseCertTrackApplication {
        +main(String[] args)
        +localeResolver(): LocaleResolver
    }

    class Certificate {
        +Long id
        +String employeeName
        +String certificateType
        +LocalDate issueDate
        +LocalDate expiryDate
        +String trainingProvider
        +String status
    }

    class CertificateRepository {
        <<interface>>
        +List<Certificate> findByExpiryDateBetween(LocalDate start, LocalDate end)
        +List<Certificate> findByEmployeeNameContainingIgnoreCase(String name)
    }

    class AlertService {
        -CertificateRepository certificateRepository
        +List<Certificate> getRenewalAlerts()
        +void sendEmailAlert(Certificate cert)
        +void sendSmsAlert(Certificate cert)
    }

    class CertificateController {
        -CertificateRepository certificateRepository
        -AlertService alertService
        +List<Certificate> getAllCertificates()
        +ResponseEntity<Certificate> getCertificateById(Long id)
        +Certificate createCertificate(Certificate cert)
        +ResponseEntity<Certificate> updateCertificate(Long id, Certificate details)
        +ResponseEntity<?> deleteCertificate(Long id)
        +List<Certificate> getRenewalAlerts()
    }

    HseCertTrackApplication --> CertificateController : uses
    CertificateController --> CertificateRepository : uses
    CertificateController --> AlertService : uses
    AlertService --> CertificateRepository : uses
    Certificate --> CertificateRepository : manages
```
