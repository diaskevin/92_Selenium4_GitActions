package JavaDocs_Coverage.WebDriver_Interface;


import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import testsupport.ChromeOptionsFactory;

public class Driver_quit_Test {
    WebDriver driver;

    @Test
    public void quit_test() {
        //System.setProperty("webdriver.chrome.driver",  "C:\\qa\\projectShare\\resource\\chromedriver\\chromedriver.exe");
        ChromeOptions chromeOptions = ChromeOptionsFactory.create();
        chromeOptions.addArguments("--remote-allow-origins=*");
        driver = new ChromeDriver(chromeOptions);

        driver.get("http://www.example.com");
        driver.quit();
    }
}
