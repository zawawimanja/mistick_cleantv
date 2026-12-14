# TV Malaysia — versi laptop

Buka `..\..\TV Malaysia.bat` (di Desktop) atau `start.bat` dalam folder ini.

Ia jalankan server kecil pada `http://127.0.0.1:8765/` dan buka pelayar.

## Kenapa perlu server, bukan buka index.html terus?

RTMKlik hanya benarkan stream HLS dimainkan jika permintaan datang dengan
`Referer: https://rtmklik.rtm.gov.my/`. Pelayar tak benarkan sesiapa set header
itu dari JavaScript, jadi `server.py` jadi proksi kecil yang menambah header
tersebut. Ia tidak menyimpan apa-apa — semua video diambil terus dari CDN rasmi
RTM (d25tgymtnqzu8s.cloudfront.net).

## Cara main

Semua 26 saluran main **dalam app** — tiada redirect.

- **RTM** — player sendiri (hls.js), tiada login.
- **MYTV Mana-Mana** — dibenam (iframe), tiada login.
- **Tonton (TV3/TV9/8TV/DidikTV)** — dibenam juga. Tonton lambat sikit (10–20 saat)
  dan perlu login sekali. Kalau skrin kekal hitam, tekan **Buka tab baru**.

Butang di bar atas: **Muat semula**, **Buka tab baru**, **Tutup** (atau tekan Esc).
Tekan **/** untuk terus fokus ke kotak carian. Kotak carian menapis semua saluran serta-merta.

## Saluran

**Main terus (RTM):** TV1, TV2, TV Okey, Berita RTM, Sukan RTM, TV6.
Sukan RTM dan TV6 hanya bersiaran pada waktu tertentu.

**Tonton (login percuma sekali):** TV3, TV9, 8TV, DidikTV.

**MYTV Mana-Mana (percuma, tanpa akaun):** TV AlHijrah, TVS, Bernama TV,
Astro Awani, MySports, Siara TV, Selangor TV, TV Ikim, Borneo TV, USIM TV.

**Berita antarabangsa (MYTV):** CNA, Al Jazeera, NHK World, DW, Euronews, Arirang.

## Fail

- `server.py` — proksi + server statik
- `index.html` — antara muka pemain
- `hls.min.js` — pemain HLS untuk pelayar (hls.js 1.5.17)
- `start.bat` — butang mula

## Hentikan

Tekan `Ctrl+C` dalam tetingkap hitam, atau tutup tetingkap itu.
