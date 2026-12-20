# İTÜ Mobil Morphe Yamaları

**[English](README.md)** | **Türkçe**

**İTÜ Mobil** (`com.v2.itumobil` v4.2.1) için topluluk Morphe yamaları.

## ❓ Özellikler

- **Kepler Otomatik Son Dönem Seçimi:** Kepler not ve ders ekranlarında en son dönemi otomatik olarak seçer.
- **İTÜ Kart Hızlı Yükleme Kısayolu:** Ana Ekrandaki bakiye çubuğuna veya Profil'deki bakiyeye dokunarak Kampüs Kart ekranını doğrudan uygulama içinde açar.
- **İTÜ Portal Menü Kısayolu:** `İTÜ 250. Yıl` öğesini **İTÜ Portal** ile değiştirir (yan menüde, `Kısayol Ekle` ekranında ve portal içindeki kartlara uzun basarak alt kısayol ekleme desteğiyle).
- **WebView Oturum Kalıcılığı, Hızlı Yükleme & Otomatik Giriş:**
  - Çerezler kalıcı tutulur ve WebView içinde Autofill etkinleştirilir.
  - `girisv3.itu.edu.tr` ve `webmail.itu.edu.tr` için isteğe bağlı **"Beni Hatırla"** (**Android Keystore / AES-256-GCM** şifreli saklama; çıkışta otomatik silinir).
  - Hızlı Yükleme butonları (`+` / `=`), İTÜ Portal'dan otomatik yemek fiyatı algılama, varsayılan **`Alt: 240 ₺ · Hedef: 840 ₺ · Yemek: 60 ₺`** ve Ana Ekranda renk göstergeli **`Tamamla`** butonu.
  - İTÜ Portal içindeki `Sanal POS İşlemleri` kartının uygulama içinde açılması.
  - Yükleme sonrası Ana Ekran bakiyesinin Profil / Kampüs Kart'tan anında güncellenmesi.
  - İsteğe bağlı **`Tarayıcıda Yükle`** (varsayılan tarayıcı Custom Tab) butonu.

## 🚀 Kurulum (`INSTALL_FAILED_MISSING_SPLIT` hatası olmadan)

Aşağıdaki butona tıklayın veya [Morphe Manager](https://github.com/MorpheApp/morphe-manager/releases/latest) kaynaklarına bu adresi ekleyin:
https://github.com/Makroselo/itu-mobil-morphe-patches

<a href="https://morphe.software/add-source?github=Makroselo/itu-mobil-morphe-patches">
  <img src=".github/assets/add-to-morphe.svg" alt="Add to Morphe" height="48">
</a>

> [!WARNING]
> **İTÜ Mobil'in hazır APK'sı henüz internette yok**, ancak yakın zamanda eklenecektir (APKMirror incelemesi bekliyor). O zamana kadar yamalamadan önce Play Store'daki uygulamadan kendi tek parça `.apk` dosyanızı oluşturmanız gerekir (aşağıdaki **APK'yı Hazırlama** kısmına bakın). Normal APK çıkarıcılar `INSTALL_FAILED_MISSING_SPLIT` hatası verir.

### APK'yı Hazırlama
Play Store, İTÜ Mobil'i **parçalı (split APK)** olarak indirdiği için önce tek parça haline getirin:
1. Telefonunuza [AntiSplit-M](https://github.com/AbdurazaaqMohammed/AntiSplit-M) uygulamasını kurun ve açın.
2. **Select from installed apps** → **İTÜ Mobil** seçip tek parça `.apk` olarak kaydedin.

### Kurulum
1. Önce Play Store'daki orijinal **İTÜ Mobil** uygulamasını kaldırın (imza farklı olacağı için üzerine kurulamaz).
2. [Morphe Manager](https://github.com/MorpheApp/morphe-manager/releases/latest)'ı indirip açın, AntiSplit-M ile oluşturduğunuz **tek parça İTÜ Mobil `.apk`** dosyasını seçin *(AntiSplit-M'nin kendi kurulum dosyasını değil!)*, yamaları uygulayıp kurun.

### 💡 Ödeme / Kart Doldurma Notu
- Uygulama içi **WebView**'da kart bilgileri hiçbir şekilde saklanmaz; sistem Otomatik Doldurma (Autofill) servisi (ör. Samsung Pass / Bitwarden) desteklenir.
- Tarayıcınızda (Chrome vb.) kayıtlı kartları kullanmak için `Hızlı Yükleme` başlığındaki **`Tarayıcıda Yükle`** butonunu kullanabilirsiniz (varsayılan tarayıcının Custom Tab'ında açılır).

## 🩹 Güncel Sürüm

En son sürüm ve yama listesi için [Releases](https://github.com/Makroselo/itu-mobil-morphe-patches/releases/latest) sayfasına ve [PATCHES.md](PATCHES.md) dosyasına bakabilirsiniz.

## 🛠️ Yerelde Derleme

- `./gradlew buildAndroid` komutunu çalıştırın.
- Oluşan `.mpp` dosyası `patches/build/libs/patches-*.mpp` konumunda bulunur.
- [Morphe-Desktop](https://github.com/MorpheApp/morphe-desktop) ile diğer yama paketleri gibi uygulayabilirsiniz.

## 📜 Lisans

Makroselo İTÜ Mobil Yamaları [GNU General Public License v3.0](LICENSE) ile lisanslanmıştır.
