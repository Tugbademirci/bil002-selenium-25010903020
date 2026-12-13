package tr.edu.sakarya.bil002.web.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final By kullaniciAdi = By.id("username");
    private final By sifre = By.id("password");
    private final By girisButonu = By.cssSelector("#login button");
    private final By mesaj = By.id("flash");
    private final By baslik = By.cssSelector(".example h2");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }
    public void sayfayiAc() {
        driver.get("https://the-internet.herokuapp.com/login");
        wait.until(ExpectedConditions.visibilityOfElementLocated(kullaniciAdi));
    }
    public void girisYap(String kullanici, String parola) {
        WebElement ad = wait.until(ExpectedConditions.visibilityOfElementLocated(kullaniciAdi));
        WebElement parolaAlani = wait.until(ExpectedConditions.visibilityOfElementLocated(sifre));
        ad.clear();
        parolaAlani.clear();
        if (!kullanici.isEmpty()) ad.sendKeys(kullanici);
        if (!parola.isEmpty()) parolaAlani.sendKeys(parola);
        wait.until(ExpectedConditions.elementToBeClickable(girisButonu)).click();
    }
    public String mesajGetir() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(mesaj)).getText();
    }
    public String baslikGetir() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(baslik)).getText();
    }
    public boolean girisSayfasindaMi() {
        return wait.until(ExpectedConditions.urlContains("/login"));
    }
}
