package sel.automation.practice.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.WebDriverRunner;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.log4j.BasicConfigurator;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import sel.automation.practice.listeners.TestWatcherExtension;

@ExtendWith(TestWatcherExtension.class)
public class BaseTest {

    protected WebDriver driver;


    @BeforeEach
    public void setup() {
        //Log4J configuration
        BasicConfigurator.configure();

        Configuration.timeout = 10000;

        //WebDriver setup
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        WebDriverRunner.setWebDriver(driver);
        driver.manage().window().maximize();
    }

    @AfterEach
    public void quitForever() {

        if (driver != null) {
            driver.manage().deleteAllCookies();
            driver.quit();
        }

    }
}
