package tr.edu.sakarya.bil002.web.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class DynamicControlsPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final By onayKutusu = By.cssSelector("#checkbox-example input[type='checkbox']");
    private final By onayButonu = By.cssSelector("#checkbox-example button");
    private final By metinAlani = By.cssSelector("#input-example input");
    private final By metinButonu = By.cssSelector("#input-example button");
    private final By onayMesaji = By.cssSelector("#checkbox-example #message");
    private final By metinMesaji = By.cssSelector("#input-example #message");

    public DynamicControlsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }
    public void sayfayiAc() {
        driver.get("https://the-internet.herokuapp.com/dynamic_controls");
        wait.until(ExpectedConditions.visibilityOfElementLocated(onayKutusu));
    }
    public void onayKutusunuKaldir() {
        wait.until(ExpectedConditions.elementToBeClickable(onayButonu)).click();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(onayKutusu));
        wait.until(ExpectedConditions.textToBePresentInElementLocated(onayButonu, "Add"));
    }
    public void onayKutusunuEkle() {
        wait.until(ExpectedConditions.elementToBeClickable(onayButonu)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(onayKutusu));
        wait.until(ExpectedConditions.textToBePresentInElementLocated(onayButonu, "Remove"));
    }
    public boolean onayKutusuVarMi() {
        return driver.findElements(onayKutusu).stream().anyMatch(e -> e.isDisplayed());
    }
    public void metinAlaniniEtkinlestir() {
        wait.until(ExpectedConditions.elementToBeClickable(metinButonu)).click();
        wait.until(d -> d.findElement(metinAlani).isEnabled());
        wait.until(ExpectedConditions.textToBePresentInElementLocated(metinButonu, "Disable"));
    }
    public void metinAlaniniDevreDisiBirak() {
        wait.until(ExpectedConditions.elementToBeClickable(metinButonu)).click();
        wait.until(d -> !d.findElement(metinAlani).isEnabled());
        wait.until(ExpectedConditions.textToBePresentInElementLocated(metinButonu, "Enable"));
    }
    public boolean metinAlaniEtkinMi() {
        return driver.findElement(metinAlani).isEnabled();
    }
    public void metinYaz(String metin) {
        wait.until(ExpectedConditions.elementToBeClickable(metinAlani)).sendKeys(metin);
    }
    public String metinGetir() {
        return driver.findElement(metinAlani).getDomProperty("value");
    }
    public String onayMesajiGetir() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(onayMesaji)).getText();
    }
    public String metinMesajiGetir() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(metinMesaji)).getText();
    }
}
