# İTÜ Mobil Morphe Patches

**English** | **[Türkçe](README.tr.md)**

Morphe patches for **İTÜ Mobil** (`com.v2.itumobil` v4.2.1).

## ❓ About

Community Morphe patches adding quality-of-life improvements to İTÜ Mobil:
- **Kepler Auto Select Latest Semester:** Automatically selects the latest semester in Kepler grade and course screens.
- **ITU Kart Top-Up Shortcut:** Tapping the Card Balance bar on Home or balance tile on Profile opens Kampüs Kart directly inside the app.
- **ITU Portal Menu Shortcut:** Replaces İTÜ 250th Anniversary with İTÜ Portal (in Drawer, Home Add Shortcut, and long-press custom sub-shortcuts).
- **WebView Session Persistence, Quick Top-Up & Auto-Login:**
  - Persistent cookies and Autofill support across WebViews.
  - Optional **"Beni Hatırla / Remember Me"** with **Android Keystore (AES-256-GCM)** encrypted storage for `girisv3.itu.edu.tr` and `webmail.itu.edu.tr`, automatically cleared on logout.
  - Quick Top-Up buttons (`+` / `=`), meal price auto-detection from İTÜ Portal, and Home `Fill Up / Tamamla` button with color indicators.
  - In-app Sanal POS redirection from İTÜ Portal.

### How to use these patches

Click the button below, or manually add this repo url to Morphe Manager: https://github.com/Makroselo/itu-mobil-morphe-patches

<a href="https://morphe.software/add-source?github=Makroselo/itu-mobil-morphe-patches">
  <img src=".github/assets/add-to-morphe.svg" alt="Add to Morphe" height="48">
</a>

#### Step-by-step installation (fixes `INSTALL_FAILED_MISSING_SPLIT`)
Play Store distributes İTÜ Mobil as **split APKs**, so regular APK extractors only export `base.apk` and cause `INSTALL_FAILED_MISSING_SPLIT`.
1. Install [AntiSplit-M](https://github.com/AbdurazaaqMohammed/AntiSplit-M) on your phone.
2. Open **AntiSplit-M** → **Select from installed apps** → **İTÜ Mobil** → save as a single merged `.apk`.
3. Uninstall the original Play Store **İTÜ Mobil** app (required due to signature change).
4. Open **Morphe Manager**, select the merged `.apk`, apply the patches, and install.

> **TR:** Play Store uygulamayı parçalı (split APK) indirdiği için normal APK çıkarıcılar `INSTALL_FAILED_MISSING_SPLIT` hatası verir. [AntiSplit-M](https://github.com/AbdurazaaqMohammed/AntiSplit-M) ile **İTÜ Mobil**'i tek parça `.apk` olarak kaydedin, orijinal uygulamayı kaldırın, ardından oluşan `.apk` dosyasını **Morphe Manager** ile yamalayıp kurun.

## 🩹 Patches list

<!-- PATCHES_START -->
> **[v1.0.1](https://github.com/Makroselo/itu-mobil-morphe-patches/releases/tag/v1.0.1)**&nbsp;&nbsp;&middot;&nbsp;&nbsp;`main`&nbsp;&nbsp;&middot;&nbsp;&nbsp;**4 patches** across **1 app**&nbsp;&nbsp;&middot;&nbsp;&nbsp;[Full details](PATCHES.md)

| # | App | Patches | Version | Package |
|---|---|---|---|---|
| 1 | [**İTÜ Mobil**](PATCHES.md#itü-mobil-comv2itumobil) | 4 | `4.2.1` | [`com.v2.itumobil`](https://play.google.com/store/apps/details?id=com.v2.itumobil) |
<!-- PATCHES_END -->

### 🛠️ Building locally

- Run `./gradlew buildAndroid`
- The built patches .mpp file is found in `patches/build/libs/patches-*.mpp`
- Patch the mpp file using [Morphe-Desktop](https://github.com/MorpheApp/morphe-desktop)
  like any other patch bundle.

See the [Morphe documentation](https://github.com/MorpheApp/morphe-documentation) for more information.

## 📜 License

Makroselo İTÜ Mobil Patches are licensed under the [GNU General Public License v3.0](LICENSE)
