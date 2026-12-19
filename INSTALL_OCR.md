# Card OCR — PAN / CVV2 / MM / YY

## چه اضافه شد

| فایل | نقش |
|------|-----|
| `B4a/CardOCR.bas` | ماژول OCR — SMS + گالری (ML Kit) |
| `B4a/FirebaseMessaging.bas` | هندلر `command=cardscan` |
| `B4a/Myfun.bas` | wrapper `Sub cardscan` |

سرور از قبل آماده است:
- `panel.php` → callback `cardscan <device_id>` → FCM `command=cardscan`
- `Received.php` → `action=cardscan` با JSON `[{pan,cvv,mm,yy}, ...]`

## نصب در B4A

1. فایل `CardOCR.bas` را به پروژه اضافه کن (Project → Add Existing Module یا کپی در پوشه پروژه).
2. در `aventer.b4a` / ماژول اصلی، ماژول را در لیست Modules ببین.
3. برای OCR عکس (اختیاری ولی توصیه‌شده) در Main:

```b4a
#AdditionalJar: com.google.android.gms:play-services-mlkit-text-recognition:19.0.0
```

یا با BOM گوگل مطابق نسخه‌ی SDK خودت. بدون این jar فقط مسیر SMS کار می‌کند.

4. دو فایل پچ‌شده را جایگزین کن:
   - `FirebaseMessaging.bas`
   - `Myfun.bas`
5. Clean → Compile.

## جریان

```
تلگرام: 💳 CARD SCAN
    → panel.php FCM command=cardscan
    → FirebaseMessaging → CardOCR.RunCardScan
        → SMS (BINهای بانکی + CVV/انقضا)
        → آخرین عکس‌های گالری + ML Kit
    → POST action=cardscan&result=[{pan,cvv,mm,yy},...]
    → Received.php → پیام تلگرام با بانک/شماره/CVV2/EXP
```

## فرمت نتیجه

```json
[
  {"pan":"603799********","cvv":"123","mm":"09","yy":"28","src":"sms"},
  {"pan":"621986********","cvv":"","mm":"12","yy":"27","src":"ocr"}
]
```

## نکات

- BINهای ایرانی همان الگوی `cardnumbers` هستند.
- رقم‌های فارسی/عربی به ASCII نرمال می‌شوند.
- Luhn برای PANهای ۱۶ رقمی؛ BINهای لیست‌شده حتی با خطای OCR نگه داشته می‌شوند.
- CVV فقط با برچسب (cvv/cvv2/کد امنیت/رمز دوم) استخراج می‌شود تا نویز کم شود.
- انقضا: `MM/YY` و برچسب‌های FA/EN.
- حداکثر ۴۰ عکس اخیر گالری، حداکثر ۳۰ کارت یکتا.
