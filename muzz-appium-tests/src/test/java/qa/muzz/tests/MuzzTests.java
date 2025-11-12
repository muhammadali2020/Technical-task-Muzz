package qa.muzz.tests;

import qa.muzz.tests.base.BaseTest;
import qa.muzz.tests.pages.LoginPage;
import qa.muzz.tests.pages.ProfilesPage;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class MuzzTests extends BaseTest {

    @Test @Order(1)
    public void loginVisible() {
        LoginPage login = new LoginPage(driver);
        assertTrue(login.isDisplayed());
    }

    @Test @Order(2)
    public void wrongUserShowsError() {
        LoginPage login = new LoginPage(driver);
        login.login("wrong", "password");
        assertTrue(login.getUserError().contains("Wrong user name"));
    }

    @Test @Order(3)
    public void wrongPasswordShowsError() {
        LoginPage login = new LoginPage(driver);
        login.login("user", "wrong");
        assertTrue(login.getPassError().contains("Wrong password"));
    }

    @Test @Order(4)
    public void successfulLoginNavigatesToProfiles() {
        LoginPage login = new LoginPage(driver);
        login.login("user", "password");
        ProfilesPage profiles = new ProfilesPage(driver);
        assertTrue(profiles.isDisplayed());
    }

    @Test @Order(5)
    public void likeAndPassProfilesUpdateCounters() {
        ProfilesPage profiles = new ProfilesPage(driver);
        for(int i=0;i<3;i++) profiles.likeProfile();
        for(int i=0;i<2;i++) profiles.passProfile();
        String counters = profiles.getCounters();
        assertTrue(counters.contains("Liked: 3"));
        assertTrue(counters.contains("Passed: 2"));
    }

    @Test @Order(6)
    public void errorAndRetryVisibleWhenOffline() {
        ProfilesPage profiles = new ProfilesPage(driver);
        assertTrue(profiles.hasError() || profiles.hasRetry());
    }
}
