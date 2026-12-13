Feature: Kullanici girisi ve cikisi

  Background:
    Given giris sayfasi acik

  Scenario: Gecerli bilgiler ile giris
    When kullanici "tomsmith" ve parola "SuperSecretPassword!" ile giris yapar
    Then guvenli alan acilmali

  Scenario Outline: Gecersiz bilgiler ile giris reddedilir
    When kullanici "<kullanici>" ve parola "<parola>" ile giris yapar
    Then giris reddedilmeli ve "<mesaj>" mesaji gorunmeli

    Examples:
      | kullanici | parola               | mesaj                     |
      | yanlis    | SuperSecretPassword! | Your username is invalid! |
      | tomsmith  | yanlis               | Your password is invalid! |
      |           | SuperSecretPassword! | Your username is invalid! |

  Scenario: Basarili giris sonrasi cikis
    When kullanici "tomsmith" ve parola "SuperSecretPassword!" ile giris yapar
    Then guvenli alan acilmali
    When kullanici cikis yapar
    Then giris sayfasina donmeli ve cikis mesaji gorunmeli
