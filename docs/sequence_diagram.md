# مخطط التسلسل (Sequence Diagram) لعملية التنبيهات

يوضح هذا المخطط تسلسل التفاعل بين المكونات عند طلب تنبيهات التجديد.

```mermaid
sequenceDiagram
    participant User
    participant Controller as CertificateController
    participant Service as AlertService
    participant Repository as CertificateRepository
    participant DB as Database

    User->>Controller: GET /api/certificates/alerts/renewal
    Controller->>Service: getRenewalAlerts()
    Service->>Repository: findByExpiryDateBetween(today, +30 days)
    Repository->>DB: SELECT * FROM Certificates WHERE expiry_date BETWEEN ...
    DB-->>Repository: List<Certificate> alerts
    Repository-->>Service: alerts
    Service-->>Controller: alerts

    loop For each alert in alerts
        Controller->>Service: sendEmailAlert(alert)
        Service->>Service: Simulate Email Sending
        Controller->>Service: sendSmsAlert(alert)
        Service->>Service: Simulate SMS Sending
    end

    Controller-->>User: HTTP 200 OK (List of Alerts)
```
