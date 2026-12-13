package tr.edu.sakarya.bil002.web.hooks;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import tr.edu.sakarya.bil002.web.driver.DriverManager;
import java.nio.file.Files;
import java.nio.file.Path;

public class TestHooks {
    @Before
    public void testBaslat() {
        DriverManager.baslat();
    }

    @After
    public void testBitir(Scenario scenario) {
        try {
            if (scenario.isFailed() && DriverManager.getDriver() != null) {
                byte[] ekran = ((TakesScreenshot) DriverManager.getDriver())
                        .getScreenshotAs(OutputType.BYTES);
                scenario.attach(ekran, "image/png", "Basarisiz test");
                Path klasor = Path.of("target", "screenshots");
                Files.createDirectories(klasor);
                Files.write(klasor.resolve("hata-" + System.nanoTime() + ".png"), ekran);
            }
        } catch (Exception e) {
            System.out.println("Ekran goruntusu alinamadi: " + e.getMessage());
        } finally {
            DriverManager.kapat();
        }
    }
}
