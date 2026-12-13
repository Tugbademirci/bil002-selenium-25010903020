package tr.edu.sakarya.bil002.web.stepdefs;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import tr.edu.sakarya.bil002.web.driver.DriverManager;
import tr.edu.sakarya.bil002.web.pages.DynamicControlsPage;
import static org.junit.jupiter.api.Assertions.*;

public class DinamikKontrolAdimlari {
    private DynamicControlsPage page;

    @Given("dinamik kontroller sayfasi acik")
    public void sayfayiAc() {
        page = new DynamicControlsPage(DriverManager.getDriver());
        page.sayfayiAc();
    }
    @When("onay kutusu kaldirilir")
    public void kaldir() {
        page.onayKutusunuKaldir();
    }
    @Then("onay kutusu gorunmemeli")
    public void yok() {
        assertFalse(page.onayKutusuVarMi());
        assertEquals("It's gone!", page.onayMesajiGetir());
    }
    @When("onay kutusu yeniden eklenir")
    public void ekle() {
        page.onayKutusunuEkle();
    }
    @Then("onay kutusu gorunmeli")
    public void var() {
        assertTrue(page.onayKutusuVarMi());
        assertEquals("It's back!", page.onayMesajiGetir());
    }
    @Then("metin alani baslangicta devre disi olmali")
    public void baslangic() {
        assertFalse(page.metinAlaniEtkinMi());
    }
    @When("metin alani etkinlestirilir")
    public void etkinlestir() {
        page.metinAlaniniEtkinlestir();
    }
    @Then("metin alani etkin olmali")
    public void etkin() {
        assertTrue(page.metinAlaniEtkinMi());
        assertEquals("It's enabled!", page.metinMesajiGetir());
    }
    @When("metin alanina {string} yazilir")
    public void yaz(String metin) {
        page.metinYaz(metin);
    }
    @Then("metin alaninin degeri {string} olmali")
    public void deger(String metin) {
        assertEquals(metin, page.metinGetir());
    }
    @When("metin alani devre disi birakilir")
    public void devreDisiBirak() {
        page.metinAlaniniDevreDisiBirak();
    }
    @Then("metin alani devre disi olmali")
    public void devreDisi() {
        assertFalse(page.metinAlaniEtkinMi());
        assertEquals("It's disabled!", page.metinMesajiGetir());
    }
}
