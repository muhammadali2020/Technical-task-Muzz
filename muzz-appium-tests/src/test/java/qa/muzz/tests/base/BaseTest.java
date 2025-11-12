package qa.muzz.tests.base;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import java.net.URL;
import java.time.Duration;

public class BaseTest {
    protected static AppiumDriver driver;

    @BeforeAll
    public static void setup() throws Exception {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setDeviceName("Android Emulator");
        options.setApp("/absolute/path/to/app-debug.apk");
        options.setAppPackage("com.test.muzz");
        options.setAppActivity("com.test.muzz.MainActivity");
        options.setNewCommandTimeout(Duration.ofSeconds(90));
        options.setNoReset(true);

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723/"), options);
    }

    @AfterAll
    public static void teardown() {
        if (driver != null) driver.quit();
    }
}
