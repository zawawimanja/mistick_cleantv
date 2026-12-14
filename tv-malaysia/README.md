# TV Malaysia

26 saluran Malaysia, percuma, dalam satu app. Tiada akaun diperlukan kecuali
Tonton (TV3/TV9/8TV/DidikTV).

App ini tinggal dalam repo `mistick_cleantv`, dalam folder `tv-malaysia/`. Ia
projek Gradle sendiri: launcher (`launcher/`) tidak membinanya, jadi saiz dan
peraturan launcher tidak terjejas.

## Dua versi

| Versi | Untuk | Cara guna |
|---|---|---|
| `laptop/` | Laptop / PC (Chrome atau Edge) | `laptop\start.bat` |
| `app/` | Android TV / Mi TV Stick | Bina APK, kemudian pasang |

## Saluran

**MAIN TERUS — RTM** (tanpa login)
TV1 · TV2 · TV Okey · Berita RTM · Sukan RTM · TV6

**MEDIA PRIMA — TONTON** (login percuma sekali)
TV3 · TV9 · 8TV · DidikTV

**MYTV MANA-MANA** (percuma, tanpa akaun)
TV AlHijrah · TVS · Bernama TV · Astro Awani · MySports · Siara TV ·
Selangor TV · TV Ikim · Borneo TV · USIM TV

**BERITA ANTARABANGSA** (melalui MYTV)
CNA · Al Jazeera · NHK World · DW · Euronews · Arirang

## Bagaimana ia berfungsi

- **RTM** — manifest HLS rasmi RTMKlik dimainkan terus dengan ExoPlayer /
  hls.js. RTMKlik perlukan header `Referer`, jadi versi laptop guna proksi
  kecil pada `127.0.0.1` yang menambah header itu sahaja.
- **MYTV & Tonton** — dibenam dalam app (iframe di laptop, WebView di Android)
  supaya login, iklan dan DRM kekal pada penyiar. App ini tidak menyalin,
  menyimpan atau mengehos apa-apa video.

## Bina semula

```powershell
$env:ANDROID_HOME="$env:LOCALAPPDATA\Android\Sdk"
.\gradlew.bat :app:assembleDebug
```

APK keluar di `app/build/outputs/apk/debug/app-debug.apk`.

Keperluan: JDK 17+, Android SDK 34, Gradle 8.9 (wrapper disertakan).

## Nota

- Sukan RTM dan TV6 hanya bersiaran pada waktu tertentu. App akan tunjuk
  mesej "tidak bersiaran" dan berhenti mencuba.
- Semua kandungan hak milik penyiar masing-masing.
