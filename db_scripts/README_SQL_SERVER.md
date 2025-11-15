# تعليمات ربط قاعدة البيانات SQL Server

هذا الملف يحتوي على تعليمات تشغيل سكربت قاعدة البيانات وربطها بمشروع Java.

## 1. متطلبات التشغيل

1.  **SQL Server Management Studio (SSMS):** لتشغيل سكربت SQL.
2.  **SQL Server Instance:** يجب أن يكون لديك نسخة من SQL Server (Express أو Developer) مثبتة ومفعلة.

## 2. خطوات إنشاء قاعدة البيانات والجداول

1.  افتح برنامج **SQL Server Management Studio (SSMS)**.
2.  اتصل بـ **SQL Server Instance** الخاص بك.
3.  افتح الملف `create_db_and_tables.sql` الموجود في هذا المجلد.
4.  تأكد من أنك متصل بالـ **Master** قاعدة البيانات أو أي قاعدة بيانات يمكنك من خلالها إنشاء قواعد بيانات جديدة.
5.  نفذ السكربت بالكامل. سيقوم السكربت بالآتي:
    *   إنشاء قاعدة بيانات جديدة باسم `HSE_CertTrack_DB`.
    *   إنشاء جدول `Certificates` داخلها.
    *   إدخال 5 سجلات تجريبية.

## 3. ربط المشروع بقاعدة البيانات

بعد تشغيل السكربت بنجاح، يجب عليك تعديل ملف الإعدادات في مشروع Java:

1.  افتح الملف: `HSE-CertTrack/src/main/resources/application.properties`
2.  عدّل القيم التالية لتناسب إعدادات SQL Server الخاصة بك:

    ```properties
    spring.datasource.url=jdbc:sqlserver://[عنوان_الخادم]:1433;databaseName=HSE_CertTrack_DB;encrypt=true;trustServerCertificate=true
    spring.datasource.username=[اسم_المستخدم_الخاص_بك]
    spring.datasource.password=[كلمة_المرور_الخاصة_بك]
    ```

    *   **[عنوان_الخادم]:** عادةً ما يكون `localhost` أو اسم جهازك/اسم نسخة SQL Server (مثال: `SQLEXPRESS`).
    *   **[اسم_المستخدم_الخاص_بك]** و **[كلمة_المرور_الخاصة_بك]:** بيانات اعتماد تسجيل الدخول إلى SQL Server (مثال: `sa` وكلمة المرور القوية الخاصة بك).

**ملاحظة هامة:** إذا كنت تستخدم مصادقة Windows (Windows Authentication)، يمكنك إزالة اسم المستخدم وكلمة المرور من الملف وإضافة خاصية `integratedSecurity=true` إلى سطر URL (هذا يتطلب إعدادات إضافية في JDBC). لأغراض التبسيط للمبتدئين، يفضل استخدام مصادقة SQL Server.
