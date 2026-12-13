\# BIL 002 - Selenium ve Cucumber Web Otomasyonu



\## Projenin Amacı



Bu proje, BIL 002 Yazılım Doğrulama ve Sınama

dersi dönem projesinin ikinci kısmını kapsamaktadır.



Selenium WebDriver ve Cucumber kullanılarak

web uygulamasının uçtan uca test edilmesi

amaçlanmaktadır.



\## Test Edilen Uygulama



https://the-internet.herokuapp.com



Uygulama, web otomasyon testleri için hazırlanmış

bir deneme sitesidir.



Dinamik web elemanlarının test edilmesine ve

pozitif/negatif test senaryolarının oluşturulmasına

uygun olması nedeniyle seçilmiştir.



\## Test Edilecek Akışlar



\- Geçerli kullanıcı girişi

\- Geçersiz kullanıcı girişi

\- Kullanıcı çıkışı

\- Dinamik onay kutusu işlemleri

\- Metin alanının etkinleştirilmesi

\- Metin alanının devre dışı bırakılması



\## Kullanılan Teknolojiler



\- Java 17

\- Maven

\- Selenium WebDriver 4

\- Cucumber-JVM

\- JUnit 5

\- Google Chrome

\- Page Object Model (POM)



\## Testlerin Çalıştırılması



Normal mod:



&#x20;   mvn test



Headless mod:



&#x20;   mvn test -Dheadless=true



\## Proje Dosya Yapısı



\- driver: WebDriver ve tarayıcı yönetimi

\- hooks: Senaryo başlangıcı, bitişi ve hata ekran görüntüleri

\- pages: Page Object Model sınıfları

\- stepdefs: Cucumber adım tanımları

\- runner: Cucumber test çalıştırıcısı

\- features: Gherkin test senaryoları



\## Test Sonuçları



Test tarihi: 13.12.2026



| Ölçüt | Sonuç |

|---|---:|

| Feature dosyası | 2 |

| Senaryo tanımı | 7 |

| Çalıştırılan test vakası | 9 |

| Başarılı test | 9 |

| Başarısız test | 0 |

| Atlanan test | 0 |

| Başarı oranı | %100 |

| Page Object sınıfı | 3 |

| Test süresi | 61,38 saniye |



\## Kullanılan Test Teknikleri



\- Pozitif ve negatif fonksiyonel testler

\- Scenario Outline ve Examples

\- Page Object Model

\- Explicit Wait (WebDriverWait)

\- JUnit assertion kontrolleri

\- Headless tarayıcı çalıştırma

\- Başarısız senaryolarda ekran görüntüsü alma



\## Test Raporları



\- \[Cucumber HTML Raporu](docs/sonuclar/cucumber-report.html)

\- \[Cucumber JSON Raporu](docs/sonuclar/cucumber-report.json)



!\[Selenium Cucumber Test Sonuçları](docs/img/Selenium-Cucumber-Test-Sonuclari.png)



\## CI/CD



GitHub Actions iş akışı, main dalına yapılan gönderimlerde

Selenium ve Cucumber testlerini headless modda çalıştıracak

şekilde yapılandırılmıştır.



\## Proje Durumu



Yerel ortamda gerçekleştirilen dokuz web otomasyon

testinin tamamı başarıyla sonuçlanmıştır.

