# Panduan Build APK Android — NAVRAT ID

Paket proyek ini sudah dikonfigurasi siap kompilasi menjadi file **.APK Android** menggunakan **Capacitor** (baik otomatis di cloud via GitHub Actions tanpa Android Studio, maupun lokal di komputer).

## Identitas Aplikasi
- **Nama Aplikasi**: NAVRAT ID
- **Package / App ID**: `id.navrat.sar`
- **Versi**: 1.0.0 (Build 1)
- **Orientasi**: portrait
- **Izin GPS GNSS**: `ACCESS_FINE_LOCATION` & `ACCESS_COARSE_LOCATION`

---

## Cara 1: Build APK Gratis Otomatis via GitHub Actions (Tanpa Laptop Berat)
1. Buat repository baru di GitHub (misal `navrat-id-apk`).
2. Ekstrak seluruh isi ZIP ini lalu upload/push ke repository tersebut (pastikan folder `.github/workflows/build-apk.yml` ikut terunggah).
3. Buka tab **Actions** di GitHub → pilih workflow **Build Android APK** → klik **Run workflow**.
4. Tunggu ±2–3 menit sampai selesai, lalu unduh file **`app-debug.apk`** di bagian **Artifacts**.
5. Salin file APK ke HP Android dan instal!

---

## Cara 2: Build APK Lokal (Node.js + Android Studio / Gradle)
Jalankan perintah berikut di terminal dalam folder hasil ekstrak ZIP:

```bash
# 1. Pasang dependensi Capacitor
npm install

# 2. Buat proyek Android native
npx cap add android

# 3. Terapkan AndroidManifest.xml & nama aplikasi yang sudah dikonfigurasi
cp android-overrides/AndroidManifest.xml android/app/src/main/AndroidManifest.xml
cp android-overrides/strings.xml android/app/src/main/res/values/strings.xml

# 4. Sinkronkan file web offline ke dalam folder Android
npx cap sync android

# 5a. Kompilasi langsung Debug APK (membutuhkan JDK 17 & Android SDK)
cd android && ./gradlew assembleDebug
# File APK hasil berada di: android/app/build/outputs/apk/debug/app-debug.apk

# 5b. Atau buka di Android Studio untuk Build Signed Release APK (.apk / .aab)
npx cap open android
```

---

## Catatan Penggunaan Lapangan
- **GPS & Sensor Kompas** berjalan 100% offline melalui satelit GNSS & magnetometer HP tanpa kuota internet.
- Gunakan layer **Karvak 1×1 km** saat berada di area blank-spot untuk plotting UTM WGS84.
- Waypoint tersimpan lokal di memori aplikasi dan dapat diekspor ke **.GPX** atau **.CSV**.
