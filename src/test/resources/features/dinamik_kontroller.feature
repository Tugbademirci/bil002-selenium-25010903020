Feature: Dinamik web kontrolleri

  Background:
    Given dinamik kontroller sayfasi acik

  Scenario: Onay kutusunun kaldirilmasi
    When onay kutusu kaldirilir
    Then onay kutusu gorunmemeli

  Scenario: Kaldirilan onay kutusunun yeniden eklenmesi
    When onay kutusu kaldirilir
    Then onay kutusu gorunmemeli
    When onay kutusu yeniden eklenir
    Then onay kutusu gorunmeli

  Scenario: Metin alaninin etkinlestirilmesi ve veri girisi
    Then metin alani baslangicta devre disi olmali
    When metin alani etkinlestirilir
    Then metin alani etkin olmali
    When metin alanina "BIL002 Selenium" yazilir
    Then metin alaninin degeri "BIL002 Selenium" olmali

  Scenario: Etkin metin alaninin devre disi birakilmasi
    When metin alani etkinlestirilir
    Then metin alani etkin olmali
    When metin alani devre disi birakilir
    Then metin alani devre disi olmali
