package qa.muzz.tests.pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileBy;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ProfilesPage {
    private final AppiumDriver driver;
    private final WebDriverWait wait;

    private final By like = MobileBy.AccessibilityId("Like Profile");
    private final By pass = MobileBy.AccessibilityId("Pass Profile");
    private final By counter = MobileBy.AndroidUIAutomator("new UiSelector().textStartsWith(\"Liked:\")");
    private final By error = MobileBy.AndroidUIAutomator("new UiSelector().textContains(\"Oops:\")");
    private final By retry = MobileBy.AndroidUIAutomator("new UiSelector().text(\"Retry\")");

    public ProfilesPage(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(like)).isDisplayed();
    }

    public void likeProfile() { wait.until(ExpectedConditions.elementToBeClickable(like)).click(); }
    public void passProfile() { wait.until(ExpectedConditions.elementToBeClickable(pass)).click(); }

    public String getCounters() { return wait.until(ExpectedConditions.visibilityOfElementLocated(counter)).getText(); }

    public boolean hasError() {
        try { return driver.findElement(error).isDisplayed(); }
        catch (Exception e) { return false; }
    }

    public boolean hasRetry() {
        try { return driver.findElement(retry).isDisplayed(); }
        catch (Exception e) { return false; }
    }
}
