package qa.muzz.tests.pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileBy;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginPage {
    private final AppiumDriver driver;
    private final WebDriverWait wait;

    private final By username = MobileBy.AndroidUIAutomator("new UiSelector().text(\"User name\")");
    private final By password = MobileBy.AndroidUIAutomator("new UiSelector().text(\"Password\")");
    private final By loginBtn = MobileBy.AndroidUIAutomator("new UiSelector().text(\"Login\")");
    private final By errUser = MobileBy.AndroidUIAutomator("new UiSelector().textContains(\"Wrong user name\")");
    private final By errPass = MobileBy.AndroidUIAutomator("new UiSelector().textContains(\"Wrong password\")");

    public LoginPage(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(loginBtn)).isDisplayed();
    }

    public void login(String u, String p) {
        wait.until(ExpectedConditions.elementToBeClickable(username)).sendKeys(u);
        wait.until(ExpectedConditions.elementToBeClickable(password)).sendKeys(p);
        driver.findElement(loginBtn).click();
    }

    public String getUserError() { return driver.findElement(errUser).getText(); }
    public String getPassError() { return driver.findElement(errPass).getText(); }
}
