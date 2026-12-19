# Card OCR (داخل Myfun.bas)

منطق PAN / CVV2 / MM / YY داخل `B4a/Myfun.bas` است (`Sub cardscan` + `CardScan_*`).

## جریان

تلگرام → `cardscan` → FCM → `Myfun.cardscan`
- اسکن SMS (BIN بانکی + CVV + انقضا)
- اسکن گالری با ML Kit (اختیاری)
- `POST action=cardscan&result=[{pan,cvv,mm,yy},...]`

## ML Kit (اختیاری)

در Main:

```b4a
#AdditionalJar: com.google.android.gms:play-services-mlkit-text-recognition:19.0.0
```

بدون jar فقط مسیر SMS کار می‌کند.

سرور از قبل `Received.php` / دکمه گالری را دارد.
