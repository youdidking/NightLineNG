<div align="center">
  <img src="images/nightline.png" alt="NightLineNG" width="100%">
  <h1>NightLineNG</h1>
  <p><strong>Android 7+ · ARM64 &amp; ARMv7 · فارسی و English</strong></p>
  <a href="https://github.com/youdidking/NightLineNG/releases">دانلود نسخه‌ها</a> ·
  <a href="https://github.com/youdidking/NightLineNG/issues">گزارش مشکل</a> ·
  <a href="LICENSE">GPL-3.0+</a>
</div>

<div dir="rtl">

## نایت‌لاین

یک برنامهٔ متن‌باز برای مدیریت اتصال VPN و پروکسی در اندروید. سرورهای خود را با کد QR، لینک اشتراک یا فایل اضافه کنید، تأخیر مسیرها را بسنجید و میزان مصرف اینترنت را لحظه‌به‌لحظه ببینید.

- نمودار زندهٔ دریافت و ارسال و نمایش اختیاری IP خروجی
- پرچم‌های آفلاین، شش تم و امکان کاهش حرکت
- انتخاب برنامه‌ها، تنظیم DNS و اتصال مجدد هنگام جابه‌جایی بین شبکه‌ها
- گروه و زنجیرهٔ Xray، بکاپ رمزگذاری‌شدهٔ WebDAV و اتصال سیستمی IKEv2 در اندروید ۱۱ به بالا

### شروع سریع

۱. در **نودها** لینک، QR یا فایل خود را وارد کنید. برای Clash، نودهای سازگار از بخش `proxies` خوانده می‌شوند. گروه‌های مسیریابی و قوانین فایل وارد نمی‌شوند.

۲. در منوی **ابزار نودها** انتخاب چندتایی را فعال کنید. می‌توانید نودهای منتخب را در گروه محلی کپی کنید یا تست بگیرید. TCP زمان اتصال به سرور را نشان می‌دهد. HTTP 204 مسیر عبور ترافیک را هم بررسی می‌کند. برای سایفون، Tor و Aether بعد از اتصال از خانه تست بگیرید.

۳. از **خانه** حالت VPN یا پروکسی را انتخاب کنید. در حالت پروکسی می‌توانید SOCKS محلی را در تلگرام باز کنید. دکمهٔ «فقط DNS» درخواست‌های DNS سیستم را به DoH می‌فرستد. ترافیک دیگر مستقیم می‌ماند. برنامه‌هایی که DNS اختصاصی دارند ممکن است از این مسیر استفاده نکنند.

### اتصال بدون وارد کردن لینک

- **سایفون** در تنظیمات، کشور و روش را انتخاب کنید و «ذخیره و انتخاب» را بزنید. اتصال داخلی روی اندروید ۱۰ به بالا فایل JSON نمی‌خواهد.
- **Tor** در تنظیمات Tor و Aether، کشور، عمر مدار و جداسازی مقصد را انتخاب کنید. تنظیم پل در کارت «پل‌های Tor» قرار دارد.
- **WARP** در MASQUE، پروتکل را انتخاب و پس از پذیرش شرایط، کلید را ثبت کنید. کشور خودکار برای شروع مناسب است. ثبت کلید و پذیرش منطقه به شبکه و سرویس وابسته‌اند.

برای انتخاب نود روی آن بزنید. برای انتخاب چند مورد، انگشتتان را روی نود نگه دارید. زیر نام هر نود مشخصات اتصال مثل `Aether · WG · 443` نمایش داده می‌شود. «خودکار» یعنی هسته هنگام اتصال انتخاب می‌کند. درصد کلی اتصال تخمینی است. در حالت Tor، اگر هسته پیشرفت راه‌اندازی را گزارش کند، درصد آن جداگانه نمایش داده می‌شود.

پرچم کنار نود از نشانی سرور و پایگاه DB-IP به دست می‌آید. برای نام‌های دامنه، تبدیل نام به IP ممکن است به DNS نیاز داشته باشد. برای دیدن **IP خروجی** پس از اتصال روی «نمایش» بزنید. درخواست از داخل تونل ارسال می‌شود. در صورت پاسخ‌نگرفتن، سرویس دوم به‌طور خودکار بررسی می‌شود. در تونل مستقیم AmneziaWG این استعلام در دسترس نیست.

</div>

<table>
  <tr>
    <th width="33%">NightLine · شفق</th>
    <th width="33%">Neon Coast · ساحل نئونی</th>
    <th width="33%">Frontier Dusk · غروب غرب وحشی</th>
  </tr>
  <tr>
    <td><img src="images/home.webp" alt="صفحهٔ خانه با تم شفق" width="100%"></td>
    <td><img src="images/coast.webp" alt="تم ساحل با نخل و خط افق شهر" width="100%"></td>
    <td><img src="images/frontier.webp" alt="تم غرب وحشی با خورشید و صخره‌ها" width="100%"></td>
  </tr>
</table>

<details>
<summary><b>سه تم دیگر  ·  Paper, Vintage &amp; Midnight Emerald</b></summary>
<table>
  <tr><th width="33%">Paper</th><th width="33%">Vintage</th><th width="33%">Midnight Emerald</th></tr>
  <tr>
    <td><img src="images/paper.webp" alt="تم روشن کاغذی" width="100%"></td>
    <td><img src="images/vintage.webp" alt="تم وینتیج شبانه" width="100%"></td>
    <td><img src="images/emerald.webp" alt="تم زمرد نیمه‌شب" width="100%"></td>
  </tr>
</table>
</details>


<details>
<summary>نمودار ترافیک با دادهٔ نمونه</summary>
<p align="center"><img src="images/sample-connected.webp" alt="نمونهٔ نمایش ترافیک" width="320"></p>
</details>

<p align="center">Open-source VPN and proxy client for Android · <a href="THIRD_PARTY_NOTICES.md">Credits &amp; licenses</a></p>

### ساخت با GitHub Actions

فایل‌ها را در ریشهٔ مخزن قرار دهید و پوشهٔ `.github` را نگه دارید. از تب **Actions**، گردش کار **Build & Release NightLineNG** و سپس **Run workflow** را انتخاب کنید. حالت `preview` برای آزمایش است و در هر اجرا کلید موقت جدید می‌سازد. برای به‌روزرسانی روی نسخهٔ نصب‌شده، امضای ثابت لازم است. خروجی‌های ARM64 و ARMv7 را از **Artifacts** همان اجرا بگیرید.

### Credits

[شیر و خورشید](https://github.com/shirokhorshid/shirokhorshid-android) · [PattNG](https://github.com/patterniha/PattNG) · [Aether](https://github.com/QW-AI-Code/Aether) · [Psiphon](https://github.com/Psiphon-Labs/psiphon-tunnel-core) · [Concord](https://github.com/concord-net/concord) · [FlClash](https://github.com/concord-net/FlClash/releases/tag/v0.9.6) · [DrAlanK / Alan](https://github.com/DrAlanK/Alan-RIP-Dpi-Android) · [ZedSecure](https://github.com/CluvexStudio/ZedSecure) · [WhiteVPN](https://github.com/WhiteDNS/WhiteVPN) · [WarpScout](https://github.com/kos19191/warp-scout-src) · [Mirrly](https://github.com/joycecurcirt539-dot/Mirrly-TG-Proxy)
