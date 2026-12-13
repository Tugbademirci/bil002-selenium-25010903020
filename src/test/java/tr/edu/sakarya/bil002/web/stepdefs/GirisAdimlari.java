package tr.edu.sakarya.bil002.web.stepdefs;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import tr.edu.sakarya.bil002.web.driver.DriverManager;
import tr.edu.sakarya.bil002.web.pages.LoginPage;
import tr.edu.sakarya.bil002.web.pages.SecurePage;
import static org.junit.jupiter.api.Assertions.*;

public class GirisAdimlari {
    private LoginPage login;
    private SecurePage secure;

    @Given("giris sayfasi acik")
    public void girisSayfasiAcik() {
        login = new LoginPage(DriverManager.getDriver());
        secure = new SecurePage(DriverManager.getDriver());
        login.sayfayiAc();
    }
    @When("kullanici {string} ve parola {string} ile giris yapar")
    public void girisYap(String kullanici, String parola) {
        login.girisYap(kullanici, parola);
    }
    @Then("guvenli alan acilmali")
    public void guvenliAlan() {
        assertTrue(secure.guvenliAlandaMi());
        assertEquals("Secure Area", secure.baslikGetir());
        assertTrue(secure.mesajGetir().contains("You logged into a secure area!"));
    }
    @Then("giris reddedilmeli ve {string} mesaji gorunmeli")
    public void girisReddedildi(String mesaj) {
        assertTrue(login.girisSayfasindaMi());
        assertEquals("Login Page", login.baslikGetir());
        assertTrue(login.mesajGetir().contains(mesaj));
    }
    @When("kullanici cikis yapar")
    public void cikisYap() {
        secure.cikisYap();
    }
    @Then("giris sayfasina donmeli ve cikis mesaji gorunmeli")
    public void cikisDogrula() {
        assertTrue(login.girisSayfasindaMi());
        assertEquals("Login Page", login.baslikGetir());
        assertTrue(login.mesajGetir().contains("You logged out of the secure area!"));
    }
}
