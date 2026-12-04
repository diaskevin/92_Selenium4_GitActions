package JavaDocs_Coverage.WebDriver_Interface.Navigation;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import testsupport.ChromeOptionsFactory;

public class Navigation_back_forward_to_refresh_Test {
    WebDriver driver;

    @Test
    public void navigationImport_dotmethod_test() throws InterruptedException {
        //System.setProperty("webdriver.chrome.driver",  "C:\\qa\\projectShare\\resource\\chromedriver\\chromedriver.exe");
        driver = new ChromeDriver(ChromeOptionsFactory.create());
        WebDriver.Navigation nickyNackyDo = driver.navigate();
        nickyNackyDo.to("http://www.example.com");
        Thread.sleep(1000);
        nickyNackyDo.to("tps://www.selenium.dev/selenium/web/mouse_interaction.html");
        Thread.sleep(1000);
        nickyNackyDo.back();
        nickyNackyDo.forward();
        nickyNackyDo.refresh();
        driver.quit();
    }


}
