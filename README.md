<div align="center">
  <img src="images/nightline.png" alt="NightLineNG" width="100%">
  <h1>NightLineNG</h1>
  <p><strong>Android 7+ · ARM64 &amp; ARMv7 · فارسی و English</strong></p>
  <a href="https://github.com/youdidking/NightLineNG/releases">دانلود نسخه‌ها</a> ·
  <a href="https://github.com/youdidking/NightLineNG/issues">گزارش مشکل</a> ·
  <a href="LICENSE">GPL-3.0+</a>
</div>

<div dir="rtl">

## نایت‌لاین ۱٫۲٫۰

[![Build](https://github.com/youdidking/NightLineNG/actions/workflows/build.yml/badge.svg)](https://github.com/youdidking/NightLineNG/actions/workflows/build.yml)
[![Android](https://img.shields.io/badge/Android-7%2B-13A38A)](https://github.com/youdidking/NightLineNG/releases)
[![Release](https://img.shields.io/badge/Release-1.2.0-814CD9)](https://github.com/youdidking/NightLineNG/releases/tag/v1.2.0)

نایت‌لاین یک کلاینت متن‌باز برای مدیریت VPN و پروکسی در اندروید است. اشتراک‌ها و سرورهایتان را یک‌جا نگه دارید، مسیرها را روی شبکهٔ خودتان مقایسه کنید و مشخص کنید کدام برنامه‌ها از تونل عبور کنند.

### از انتخاب نود تا اتصال

| ⚡ اتصال آسان | 📡 تست مسیر | 🗺️ وضعیت زنده |
| --- | --- | --- |
| در WARP یا MASQUE، مقصدهای پیشنهادی را مقایسه کنید و با سریع‌ترین مسیر تأییدشده وصل شوید. | برای سنجش مسیر انتخابی روی «پینگ» در خانه بزنید. در صفحهٔ نودها چند مسیر را با هم مقایسه کنید. | زمان اتصال، نمودار ترافیک و کشور خروجی را ببینید. استعلام آنلاین IP اختیاری است. |

### شش تم، یک خانه

</div>

<table align="center">
<tr><td align="center" width="33%"><img src="https://github.com/youdidking/NightLineNG/releases/download/v1.2.0/home.png" width="100%" alt="شفق"><br><b>شفق</b></td><td align="center" width="33%"><img src="https://github.com/youdidking/NightLineNG/releases/download/v1.2.0/coast.png" width="100%" alt="ساحل نئونی"><br><b>ساحل نئونی</b></td><td align="center" width="33%"><img src="https://github.com/youdidking/NightLineNG/releases/download/v1.2.0/frontier.png" width="100%" alt="غروب غرب"><br><b>غروب غرب</b></td></tr>
<tr><td align="center" width="33%"><img src="https://github.com/youdidking/NightLineNG/releases/download/v1.2.0/paper.png" width="100%" alt="کاغذی"><br><b>کاغذی</b></td><td align="center" width="33%"><img src="https://github.com/youdidking/NightLineNG/releases/download/v1.2.0/emerald.png" width="100%" alt="زمرد"><br><b>زمرد</b></td><td align="center" width="33%"><img src="https://github.com/youdidking/NightLineNG/releases/download/v1.2.0/vintage.png" width="100%" alt="وینتیج"><br><b>وینتیج</b></td></tr>
</table>

<div dir="rtl">

### راهنمای شروع

۱. از [انتشارها](https://github.com/youdidking/NightLineNG/releases/latest) نسخهٔ **ARM64** را برای بیشتر گوشی‌های جدید یا **ARMv7** را برای دستگاه‌های ۳۲ بیتی دریافت کنید.

۲. در **نودها ← افزودن** یک لینک، فایل یا QR وارد کنید. برای استفاده از روش‌های داخلی، **تنظیمات ← روش‌های اتصال** را باز کنید.

۳. نود دلخواه را انتخاب کنید و دکمهٔ روشن شدن در خانه را بزنید. برای استفاده از تونل سراسری، درخواست VPN اندروید را تأیید کنید.

### ابزارهای کاربردی

| بخش | کاربرد |
| --- | --- |
| **Tor** | اتصال مستقیم با انتخاب کشور خروجی یا اتصال با پل‌های خودکار، عمومی و دستی |
| **WARP و MASQUE** | ثبت حساب، اتصال آسان و بررسی فهرست شخصی IP و پورت |
| **مدیریت نودها** | گروه‌بندی، جست‌وجو، سنجاق کردن، مرتب‌سازی و به‌روزرسانی اشتراک‌ها |
| **مسیریابی** | تعیین مسیر ترافیک ایران، قوانین سفارشی و انتخاب برنامه‌های داخل تونل |
| **به‌روزرسانی** | بررسی نسخهٔ پایدار Xray و sing-box و نصب بستهٔ سازگار از بخش وضعیت هسته‌ها |
| **انتقال** | کپی و ارسال لینک، Base64 برای چند نود سازگار و JSON برای پیکربندی سفارشی |
| **اتصال** | Xray، sing-box، WireGuard، AmneziaWG، سایفون، Tor و پروکسی محلی |

**حریم خصوصی** · لینک کانفیگ ممکن است رمز یا کلید خصوصی داشته باشد. آن را فقط به گیرندهٔ مورد اعتماد بدهید. Base64 اطلاعات را محرمانه نمی‌کند.

<details>
<summary>تفاوت تست‌ها چیست؟</summary>

TCP زمان برقراری ارتباط با مقصد را می‌سنجد. HTTP 204 درخواست را از تونل می‌فرستد و زمان آماده‌سازی هسته را جدا می‌کند. در AmneziaWG، آزمون ICMP فقط پاسخ مقصد را می‌سنجد. پاسخ ندادن به ICMP به‌تنهایی نشانهٔ خرابی تونل نیست.

</details>

<details>
<summary>ساخت از سورس</summary>

در [GitHub Actions](https://github.com/youdidking/NightLineNG/actions/workflows/build.yml) گردش‌کار ساخت را باز کنید. برای پیش‌نمایش، حالت preview و برای ساخت هسته‌ها از سورس، native-rebuild را انتخاب کنید. به‌روزرسانی روی نصب قبلی به همان کلید امضا نیاز دارد.

</details>

</div>

<p align="center"><sub><a href="THIRD_PARTY_NOTICES.md">منابع و مجوزها</a> · <a href="https://github.com/DrAlanK/Alan-RIP-Dpi-Android">DrAlanK (Alan-RIP-Dpi)</a></sub></p>
