package tests;

import pages.LoginPage;
import utils.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    private LoginPage loginPage;

    @BeforeMethod
    public void setUpPage() {
        loginPage = new LoginPage(driver);
        loginPage.goTo();
    }

    @Test
    public void testSuccessfulLogin() {
        loginPage.login("student", "Password123");
        Assert.assertTrue(loginPage.isLoggedIn(), "Expected to be logged in");
        Assert.assertTrue(loginPage.isLogoutButtonVisible(), "Logout button should be visible");
    }

    @Test
    public void testInvalidUsername() {
        loginPage.login("wronguser", "Password123");
        Assert.assertFalse(loginPage.isLoggedIn(), "Should not be logged in");
        Assert.assertTrue(loginPage.getErrorMessage().contains("Your username is invalid!"));
    }

    @Test
    public void testInvalidPassword() {
        loginPage.login("student", "wrongpassword");
        Assert.assertFalse(loginPage.isLoggedIn(), "Should not be logged in");
        Assert.assertTrue(loginPage.getErrorMessage().contains("Your password is invalid!"));
    }

    @Test
    public void testPageTitle() {
        Assert.assertTrue(loginPage.getPageTitle().contains("Practice Test Login"));
    }
}