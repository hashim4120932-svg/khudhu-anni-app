# خُذُوا عَنِّي مَنَاسِكَكُمْ — موسوعة الحج والعمرة التفاعلية

تطبيق إسلامي شامل يعمل دون اتصال بالإنترنت (أوفلاين) بعد تثبيته، يجمع بين التأصيل الشرعي الدقيق، ونظام الشرح بمستويين، والمحاكاة البصرية المتزامنة بالصوت.

## مواصفات الحزمة
- الإصدار: `v1.3.2`
- اسم الحزمة (Package Name): `com.hashim.khudhuanni.twa`
- اسم ملف APK الناتج: `KhudhuAnni_Manasikakum.apk`
- يضم كامل ملفات الويب، والصور التوضيحية، و20 مقطعًا صوتيًا أوفلاين، وأيقونات التطبيق.

## إعداد وبناء APK عبر GitHub Actions
1. أنشئ مستودعًا جديدًا على GitHub باسم `khudhu-anni-app`.
2. ارفع محتويات هذا المجلد إلى فرع `main`.
3. (اختياري للتوقيع الرسمي Release) أضف في **Settings → Secrets and variables → Actions** المفاتيح: `KEYSTORE_BASE64`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`.
4. من تبويب **Actions** سيعمل مسار `Build Offline APK` تلقائيًا وينتج ملف `KhudhuAnni_Manasikakum.apk`.
