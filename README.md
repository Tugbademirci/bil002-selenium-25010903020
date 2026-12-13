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



\## Proje Durumu



Test otomasyon altyapısı geliştirilmektedir.

