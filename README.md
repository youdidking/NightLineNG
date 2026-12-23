<div align="center">
  <img src="images/nightline.png" alt="NightLineNG" width="100%">
  <h1>NightLineNG</h1>
  <p><strong>Android 7+ · ARM64 &amp; ARMv7 · فارسی و English</strong></p>
  <a href="https://github.com/youdidking/NightLineNG/releases">دانلود نسخه‌ها</a> ·
  <a href="https://github.com/youdidking/NightLineNG/issues">گزارش مشکل</a> ·
  <a href="LICENSE">GPL-3.0+</a>
</div>

<div dir="rtl">

## نایت‌لاین ۱٫۱٫۰

[![Build](https://github.com/youdidking/NightLineNG/actions/workflows/build.yml/badge.svg)](https://github.com/youdidking/NightLineNG/actions/workflows/build.yml)
[![Android](https://img.shields.io/badge/Android-7%2B-13A38A)](https://github.com/youdidking/NightLineNG/releases)
[![Release](https://img.shields.io/badge/Release-1.1.0-814CD9)](https://github.com/youdidking/NightLineNG/releases/tag/v1.1.0)

نایت‌لاین یک کلاینت متن‌باز برای مدیریت VPN و پروکسی در اندروید است. اشتراک‌ها و سرورهایتان را یک‌جا نگه دارید، مسیرها را روی شبکهٔ خودتان مقایسه کنید و مشخص کنید کدام برنامه‌ها از تونل عبور کنند.

### تازه‌های این نسخه

| بخش | کاربرد |
| --- | --- |
| 🌍 خانه | نقشهٔ کشور خروجی، آمار زنده و دسترسی سریع به پروتکل و مسیریابی |
| 🧭 نودها | وقتی نود TCP پاسخ نمی‌دهد، روش‌ها را به‌ترتیب آزمایش و بهترین نتیجهٔ تأییدشده را ذخیره کنید. |
| 🧅 Tor | در تنظیمات پل‌ها، فهرست عمومی را تازه کنید یا پل دستی وارد کنید. برای obfs4 و WebTunnel، پل‌های پاسخ‌گو را به ترتیب سرعت ببینید. |
| ⚡ WARP | در بخش پیشرفتهٔ WG یا MASQUE، پس از ثبت کلید، مقصدهای پیشنهادی را مقایسه کنید. |
| 🔗 انتقال | خروجی URI، Base64، WireGuard و JSON سفارشی را از منوی نود بگیرید. لینک دارای کلید خصوصی را فقط به دستگاه مورد اعتماد منتقل کنید. |

### شروع سریع

۱. از **نودها ← +** لینک، QR یا فایل وارد کنید. برای استفاده از اتصال‌های داخلی، روش دلخواهتان را از صفحهٔ خانه انتخاب کنید.

۲. روی نود بزنید و از **خانه** متصل شوید. زیر نام هر کانفیگ، هسته، روش و پورت را می‌بینید. برای نمونه، `Aether · WG · 443` یک مسیر WireGuard روی پورت ۴۴۳ است. از منوی نود، پردازش TCP را روی مسیرهای سازگار اعمال کنید.

۳. برای دیدن **IP و پرچم کشور خروجی** روی «نمایش» بزنید. این اطلاعات از داخل تونل دریافت می‌شوند. در اتصال مستقیم AmneziaWG این استعلام در دسترس نیست.

### امکانات

- **Firefox VPN** · در بخش حساب وارد شوید، کشور یا سریع‌ترین مسیر را انتخاب کنید و نوع اتصال HTTP و نسخهٔ IP را تنظیم کنید.
- **VEC و OOB** · ۲۹ گزینه برای ترافیک مستقیم TCP، تنظیم گام و نوسان آن، به‌علاوهٔ سه حالت مستقل FinalMask. این مسیر به‌تنهایی IP شما را پنهان نمی‌کند.
- **خانه** · وضعیت و پیشرفت اتصال، نمودار زندهٔ ترافیک و پینگ مسیر فعال
- **نودها** · انتخاب گروهی با نگه‌داشتن انگشت، سنجاق، مرتب‌سازی، جست‌وجو و حذف موارد تکراری
- **اتصال** · Xray، sing-box، WireGuard، AmneziaWG، WARP، MASQUE، سایفون، Tor و وارد کردن نودهای سازگار Clash
- **مسیریابی** · انتخاب برنامه‌ها، قواعد دامنه و IP، تنظیم DNS و زنجیرهٔ پروکسی
- **شخصی‌سازی** · شش تم، رابط فارسی و انگلیسی، کاهش حرکت و پشتیبان‌گیری رمزگذاری‌شده با WebDAV

- **شبکه‌های عمومی** · Riseup، VPN Gate، Opera و VeePN با فهرست مناطق هر سرویس
- **اشتراک‌گذاری** · نودها را با لمس طولانی انتخاب کنید و لینک‌های سازگار را در قالب URI یا Base64 کپی کنید. لینک‌ها شامل اطلاعات ورود هستند.
- **سایفون** · حالت خودکار و تنظیمات دستی، با انتخاب پروتکل‌های مستقیم، CDN و Conduit برای پروفایل‌های هستهٔ بومی

### انتخاب مسیر

تست **TCP** زمان برقراری ارتباط با سرور را می‌سنجد. تست **HTTP 204** زمان ارسال درخواست تا دریافت اولین بایت پاسخ معتبر را از داخل تونل می‌سنجد. زمان برقراری SOCKS و TLS در این عدد نیست. برای مسیرهایی مثل سایفون و Tor از «اتصال و تست» استفاده کنید. در تنظیمات می‌توانید تعداد نمونه‌ها، مهلت تست و بازیابی خودکار تونل را انتخاب کنید.

برای تنظیم دستی پل‌های Tor، مقصد WARP یا نام سرور MASQUE، بخش پیشرفتهٔ همان روش را باز کنید. گزینه‌های در دسترس به نسخهٔ اندروید و پروتکل انتخابی بستگی دارند.

**فهرست پل‌ها** · با باز کردن تنظیمات پیشرفته یا شروع اتصال با فهرست پویا، اگر از آخرین دریافت ۲۴ ساعت گذشته باشد، برنامه در پس‌زمینه برای تازه‌سازی فهرست تلاش می‌کند. در صورت قطع اینترنت، آخرین فهرست سالم روی دستگاه باقی می‌ماند. «استفاده از فهرست پویا» به‌روزرسانی‌ها را هنگام اتصال بعدی در نظر می‌گیرد. پل‌های انتخاب‌شده به‌صورت دستی ثابت می‌مانند.

**مسیریابی ایران** · در حالت مستقیم، ترافیک مقصدهای ایرانی خارج از تونل می‌رود. در حالت مسدودسازی، دسترسی به آن‌ها محدود می‌شود. برای AmneziaWG و کانفیگ‌های خام، قواعد داخل پروفایل ملاک هستند.

**نسخهٔ سبک** · در اجرای دستی GitHub Actions گزینهٔ `light` را فعال کنید. این خروجی از HEV استفاده می‌کند و دو جزء Concord و tun2socks را ندارد. خروجی پیش‌فرض کامل است.

### نمای برنامه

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

موتور VEC با تغییرات اختصاصی نایت‌لاین از [DrAlanK (Alan-RIP-Dpi)](https://github.com/DrAlanK/Alan-RIP-Dpi-Android) گرفته شده است. [مجوز AGPL-3.0](licenses/Alan-AGPL-3.0.txt) · [حقوق پدیدآورنده](NOTICE)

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

<div dir="rtl">

### دریافت و ساخت

از [انتشارها](https://github.com/youdidking/NightLineNG/releases) فایل **ARM64** را برای گوشی‌های ۶۴ بیتی یا **ARMv7** را برای گوشی‌های ۳۲ بیتی بگیرید. برای ساخت از سورس، در بخش **Actions** گردش کار **Build & Release NightLineNG** را اجرا کنید و خروجی‌ها را از **Artifacts** بگیرید.

</div>

<details>
<summary>Credits</summary>

[InviZible Pro](https://github.com/gedsh/InviZible) · [Orbot](https://github.com/guardianproject/orbot-android) · [Hiddify](https://github.com/hiddify/hiddify-app) · [v2rayNG](https://github.com/2dust/v2rayNG) · [Bridge Android](https://github.com/m4hdisa/Bridge-Android) · [شیر و خورشید](https://github.com/shirokhorshid/shirokhorshid-android) · [PattNG](https://github.com/patterniha/PattNG) · [Aether](https://github.com/QW-AI-Code/Aether) · [Psiphon](https://github.com/Psiphon-Labs/psiphon-tunnel-core) · [Concord](https://github.com/concord-net/concord) · [FlClash](https://github.com/concord-net/FlClash/releases/tag/v0.9.7) · [Arman VPN](https://github.com/armanlife/arman-vpn-client) · [ZedSecure](https://github.com/CluvexStudio/ZedSecure) · [WhiteVPN](https://github.com/WhiteDNS/WhiteVPN) · [WarpScout](https://github.com/kos19191/warp-scout-src) · [Mirrly](https://github.com/joycecurcirt539-dot/Mirrly-TG-Proxy)

</details>
