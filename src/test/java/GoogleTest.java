import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.junit.jupiter.api.Test;

public class GoogleTest {

    @Test
    public void openWebsite() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://example.com");

        System.out.println("title: " + driver.getTitle());

        Thread.sleep(15000);
        driver.quit();
    }
}