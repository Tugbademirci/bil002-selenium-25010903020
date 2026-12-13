package tr.edu.sakarya.bil002.web.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class SecurePage {
    private final WebDriverWait wait;
    private final By baslik = By.cssSelector(".example h2");
    private final By cikisButonu = By.cssSelector("a[href='/logout']");
    private final By mesaj = By.id("flash");

    public SecurePage(WebDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }
    public boolean guvenliAlandaMi() {
        return wait.until(ExpectedConditions.urlContains("/secure"));
    }
    public String baslikGetir() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(baslik)).getText();
    }
    public String mesajGetir() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(mesaj)).getText();
    }
    public void cikisYap() {
        wait.until(ExpectedConditions.elementToBeClickable(cikisButonu)).click();
    }
}
