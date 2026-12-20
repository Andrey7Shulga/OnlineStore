package sel.automation.practice.tests;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.extension.ExtendWith;
import sel.automation.practice.listeners.TestWatcherExtension;

import static com.codeborne.selenide.Selenide.closeWebDriver;

@ExtendWith(TestWatcherExtension.class)
public class BaseTest {

    @BeforeAll
    public static void setup() {
        Configuration.timeout = 10000;
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }
}