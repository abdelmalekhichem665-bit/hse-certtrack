-- SQL Server Script for HSE-CertTrack System

-- 1. Create the Database (if it does not exist)
IF NOT EXISTS (SELECT name FROM sys.databases WHERE name = N'HSE_CertTrack_DB')
BEGIN
    CREATE DATABASE HSE_CertTrack_DB;
END
GO

USE HSE_CertTrack_DB;
GO

-- 2. Create the Certificates Table
IF OBJECT_ID('Certificates', 'U') IS NOT NULL
    DROP TABLE Certificates;
GO

CREATE TABLE Certificates (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    employee_name NVARCHAR(255) NOT NULL,
    certificate_type NVARCHAR(255) NOT NULL,
    issue_date DATE NOT NULL,
    expiry_date DATE NOT NULL,
    training_provider NVARCHAR(255),
    status NVARCHAR(50) -- Valid, Expired, Due for Renewal
);
GO

-- 3. Insert Sample Data
INSERT INTO Certificates (employee_name, certificate_type, issue_date, expiry_date, training_provider, status) VALUES
('أحمد بلال', 'الإسعافات الأولية', '2024-01-15', '2026-01-15', 'مركز سوناطراك للتدريب', 'Valid'),
('فاطمة الزهراء', 'سلامة العمل في المرتفعات', '2023-05-20', '2025-05-20', 'HSE Global', 'Valid'),
('محمد الأمين', 'إدارة المخاطر (ISO 45001)', '2022-11-01', '2024-11-01', 'المعهد الوطني للسلامة', 'Expired'),
('خديجة عمار', 'مكافحة الحرائق', '2024-08-10', '2025-08-10', 'Sonatrach Fire Academy', 'Valid'),
('علي بن ناصر', 'القيادة الآمنة', '2024-10-05', '2024-12-05', 'مؤسسة النقل الآمن', 'Due for Renewal');
GO

-- 4. Select all data to confirm insertion
SELECT * FROM Certificates;
GO
