# FPS Menu Mod (Fabric, Minecraft 1.21.1)

Bu proje **client-side** bir Fabric mod'udur:
- Ana menuye (TitleScreen) sag ust kosede "FPS Ayarlari" butonu ekler.
- Bu buton, bulut/sis/parcaciklar/golge/vsync gibi ayarlari acip kapatabildigin
  ve render mesafesi/FPS limitini degistirebildigin bir config ekrani acar.
- Ayarlar `config/fpsmenumod.json` dosyasinda saklanir ve oyunu her actiginda
  otomatik uygulanir.

## ONEMLI: Neden bu jar hazir gelmiyor?

Bu kodu yazan ortamda internet erisimi yok. Fabric mod'lari derlemek icin
Gradle'in resmi Minecraft/Fabric/Yarn kutuphanelerini internetten indirmesi
gerekiyor (Mojang'in oyun dosyalari telifli oldugu icin bunlari ben saglayamam,
sen kendi hesabinla/loom araciyla resmi kaynaktan indirmen gerekiyor - bu
normal ve yasal bir modding surecidir). Bu yuzden sana **tam kaynak kod
projesini** hazirladim; senin bilgisayarinda tek komutla derleyip .jar
uretebilirsin.

## Derleme Adimlari

1. [Java 21 (JDK)](https://adoptium.net/) kurulu oldugundan emin ol.
2. [Gradle 8.8+](https://gradle.org/install/) kurulu oldugundan emin ol
   (Not: gradlew wrapper dosyalari bu pakette yok, o yuzden global Gradle
   kurulumu kullanacagiz - normalde `gradle wrapper` komutuyla wrapper'i
   kendine de olusturabilirsin).
3. Bu klasoru bilgisayarina indir/ac (zip'i cikart).
4. Terminal/CMD ile klasore gir:
   ```
   cd fpsmenumod
   ```
5. Derle:
   ```
   gradle build
   ```
   (Internet baglantisi gerekli; Minecraft/Fabric/Yarn dosyalari ilk seferde inecek.)
6. Derleme bitince jar dosyan burada olacak:
   ```
   build/libs/fpsmenumod-1.0.0.jar
   ```

## Kurulum (Oyunda Kullanmak Icin)

1. [Fabric Loader](https://fabricmc.net/use/) ile Minecraft 1.21.1 kur.
2. [Fabric API](https://modrinth.com/mod/fabric-api) modunu indir (bu mod buna bagimli).
3. Ikisini de `.minecraft/mods` klasorune, kendi urettigin
   `fpsmenumod-1.0.0.jar` ile birlikte koy.
4. Fabric profiliyle oyunu baslat. Ana menude sag ustte "FPS Ayarlari"
   butonunu goreceksin.

## Telefondan (Android) GitHub Actions ile Derleme

Bilgisayarın olmadan, sadece telefonla jar'ı GitHub'a ücretsiz derletebilirsin:

1. **github.com**'da hesabın yoksa ücretsiz bir hesap ac.
2. Sag ustten **"+" > "New repository"** ile yeni bir repo olustur
   (isim onemsiz, orn. `fpsmenumod`, Public secebilirsin).
3. Repo acildiktan sonra **"Add file" > "Upload files"** butonuna bas.
4. Bu zip'i telefonunda cikart (herhangi bir dosya yoneticisi/zip uygulamasiyla),
   sonra cikan **fpsmenumod klasorunun ICINDEKI TUM dosya ve klasorleri**
   (build.gradle, settings.gradle, gradle.properties, README.md, src/ klasoru,
   .github/ klasoru) upload ekranina surukle/sec.
   - Tarayicinda "Masaustu sitesi" (Desktop site) modunu acarsan surukle-birak
     daha kolay calisir.
   - Klasor yapisi bozulmadan yuklendiginden emin ol (src/main/java/... gibi).
5. Altta bir commit mesaji yaz, **"Commit changes"** ile onayla.
6. Repo'nun ust menusunden **"Actions"** sekmesine gir. "Build Fabric Mod"
   isimli bir calisma otomatik baslamis olacak (birkac dakika surer).
7. Yesil tik gorunce calismanin uzerine tikla, en altta **"Artifacts"**
   bolumunde **fpsmenumod-jar** dosyasini indir (bu bir zip'tir, icinde
   gercek `.jar` dosyan var).
8. Indirdigin zip'i ac, icindeki `.jar` dosyasini MojoLauncher'daki
   ilgili instance'in `mods` klasorune tasi.

Not: Actions sekmesi calismazsa (kirmizi X), calismaya tikla ve hata logunu
oku - genelde eksik/yanlis yuklenmis bir dosyadan kaynaklanir.


Yarn mapping'leri (metod/degisken isimleri) Minecraft surumleri arasinda
degisebiliyor. `FpsMenuModClient.java` icindeki `options.getXxx()` satirlarinda
hata alirsan, IDE'nde (IntelliJ IDEA + Fabric plugin onerilir) `client.options.`
yazip otomatik tamamlamadan o surume ait dogru metod adini bulup
degistirebilirsin. Bu, aktif Fabric modlamada sik karsilasilan normal bir
durumdur.
