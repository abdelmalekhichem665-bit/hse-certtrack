# دليل المستخدم التفاعلي لنظام HSE-CertTrack

**المؤلف:** Manus AI
**التاريخ:** نوفمبر 2025
**الإصدار:** 1.0

---

## 1. مقدمة عن نظام HSE-CertTrack

نظام **HSE-CertTrack** هو حل برمجي متكامل لإدارة شهادات السلامة والصحة المهنية (HSE) لموظفي سوناطراك. يهدف النظام إلى تحسين الامتثال للمعايير الأمنية، تقليل المخاطر، وضمان سلامة العمليات من خلال نظام تنبيهات ذكي وتقارير متقدمة.

## 2. متطلبات التشغيل والبيئة

للبدء في استخدام وتشغيل مشروع HSE-CertTrack، تحتاج إلى البيئة التالية:

| المكون | الوصف |
| :--- | :--- |
| **بيئة التطوير (IDE)** | Eclipse IDE for Enterprise Java and Web Developers (موصى به) |
| **لغة البرمجة** | Java Development Kit (JDK) 17 أو أحدث |
| **أداة البناء** | Apache Maven (مدمج في Eclipse) |
| **قاعدة البيانات** | Microsoft SQL Server (أي إصدار) |
| **أداة إدارة DB** | SQL Server Management Studio (SSMS) |

## 3. خطوات إعداد المشروع في Eclipse

### 3.1. استيراد المشروع

1.  افتح **Eclipse IDE**.
2.  اذهب إلى `File` -> `Import...`.
3.  اختر `Maven` -> `Existing Maven Projects`.
4.  اضغط على `Next`.
5.  اضغط على `Browse...` واختر مجلد المشروع الرئيسي `HSE-CertTrack`.
6.  تأكد من تحديد ملف `pom.xml` واضغط على `Finish`.

### 3.2. تحديث تبعيات Maven

بمجرد استيراد المشروع، سيقوم Eclipse تلقائيًا بتنزيل جميع التبعيات المذكورة في ملف `pom.xml` (مثل Spring Boot, JPA, SQL Server JDBC). إذا لم يحدث ذلك تلقائيًا:
1.  انقر بزر الماوس الأيمن على المشروع في نافذة `Package Explorer`.
2.  اختر `Maven` -> `Update Project...`.
3.  تأكد من تحديد المشروع واضغط على `OK`.

## 4. إعداد قاعدة البيانات (SQL Server)

لربط المشروع بقاعدة البيانات، اتبع الخطوات التفصيلية في الملف المرفق: `db_scripts/README_SQL_SERVER.md`.

**ملخص الخطوات:**
1.  شغل السكربت `db_scripts/create_db_and_tables.sql` باستخدام SSMS لإنشاء قاعدة البيانات `HSE_CertTrack_DB` وجدول `Certificates`.
2.  عدّل ملف `src/main/resources/application.properties` لتضمين بيانات الاتصال الصحيحة بالـ SQL Server الخاص بك (اسم المستخدم وكلمة المرور).

## 5. تشغيل النظام لأول مرة

1.  اذهب إلى ملف التطبيق الرئيسي: `src/main/java/com/sonatrach/hsectrack/HseCertTrackApplication.java`.
2.  انقر بزر الماوس الأيمن على الملف.
3.  اختر `Run As` -> `Java Application` (أو `Spring Boot App`).
4.  عندما يبدأ تشغيل التطبيق بنجاح، ستظهر رسالة في وحدة التحكم (Console) تشير إلى أن التطبيق يعمل على المنفذ `8080`.

## 6. استخدام واجهات برمجة التطبيقات (API)

النظام يعمل كـ **Backend API** ويمكن التفاعل معه باستخدام أدوات مثل Postman أو متصفح الويب.

| الوظيفة | المسار (URL) | الطريقة (Method) | الوصف |
| :--- | :--- | :--- | :--- |
| **عرض الكل** | `http://localhost:8080/api/certificates` | `GET` | استعراض جميع الشهادات. |
| **إضافة شهادة** | `http://localhost:8080/api/certificates` | `POST` | إضافة شهادة جديدة (تتطلب جسم JSON). |
| **تنبيهات التجديد** | `http://localhost:8080/api/certificates/alerts/renewal` | `GET` | عرض الشهادات التي ستنتهي صلاحيتها خلال 30 يومًا. |
| **تعديل شهادة** | `http://localhost:8080/api/certificates/{id}` | `PUT` | تحديث بيانات شهادة معينة. |
| **حذف شهادة** | `http://localhost:8080/api/certificates/{id}` | `DELETE` | حذف شهادة باستخدام رقمها التعريفي. |

## 7. الميزات اللغوية (Internationalization)

يدعم النظام ثلاث لغات: العربية، الفرنسية، والإنجليزية.

*   **تغيير اللغة:** يتم تحديد اللغة الافتراضية في ملف `HseCertTrackApplication.java` على أنها العربية (`ar`). لتغيير اللغة الافتراضية، يمكنك تعديل:
    ```java
    slr.setDefaultLocale(new Locale("en")); // لتغييرها إلى الإنجليزية
    ```
*   **ملفات الترجمة:** تقع ملفات الترجمة في `src/main/resources/messages/`:
    *   `messages_ar.properties`
    *   `messages_en.properties`
    *   `messages_fr.properties`
    *   لإضافة مصطلح جديد، قم بإضافته في جميع الملفات بنفس المفتاح.

## 8. الميزات الإضافية للمبتدئين

*   **Lombok:** تم استخدام مكتبة Lombok لتقليل الكود المتكرر (مثل Getter/Setter) في الكيانات.
*   **محاكاة التنبيهات:** خدمة `AlertService` تحتوي على دوال `sendEmailAlert` و `sendSmsAlert` التي تقوم حاليًا بطباعة رسالة في وحدة التحكم. يمكنك استبدال هذه الدوال بكود حقيقي لإرسال البريد الإلكتروني (باستخدام JavaMailSender) أو الرسائل النصية (باستخدام API مزود خدمة).
*   **التقارير:** تم تضمين تبعيات `itext` و `Apache POI` في `pom.xml`، مما يسهل عليك إضافة منطق توليد تقارير PDF و Excel في خدمة جديدة (مثل `ReportService`).

---

## 9. المخططات الهيكلية (UML)

تم توفير المخططات التالية في مجلد `docs` لمساعدتك على فهم بنية النظام:

*   `class_diagram.md`: يوضح هيكل الفئات والعلاقات بينها.
*   `sequence_diagram.md`: يوضح تدفق البيانات عند طلب تنبيهات التجديد.

---

**نتمنى لك تجربة ممتعة في تطوير نظام HSE-CertTrack!**
