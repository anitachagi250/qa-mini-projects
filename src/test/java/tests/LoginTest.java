package tests;

import pages.LoginPage;
import utils.BaseTest;
import utils.LoginDataProvider;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * LoginTest - Data Driven version
 *
 * KEY DIFFERENCE FROM PROJECT 1:
 * - Project 1: 4 separate test methods, 1 scenario each
 * - Project 2: 2 test methods, multiple scenarios each via @DataProvider
 *
 * The (dataProvider, dataProviderClass) tells TestNG:
 * "get your data from LoginDataProvider class"
 * TestNG calls this method once per row in the data provider.
 */
public class LoginTest extends BaseTest {

    private LoginPage loginPage;

    @BeforeMethod
    public void setUpPage() {
        loginPage = new LoginPage(driver);
        loginPage.goTo();
    }

    // Runs ONCE for every row in validLoginData
    // Currently 1 row = runs 1 time
    @Test(dataProvider = "validLoginData",
          dataProviderClass = LoginDataProvider.class,
          description = "Valid credentials should login successfully")
    public void testSuccessfulLogin(String username, String password) {
        System.out.println("Testing valid login: " + username);

        loginPage.login(username, password);

        Assert.assertTrue(
            loginPage.isLoggedIn(),
            "Login failed for user: " + username
        );
        Assert.assertTrue(
            loginPage.isLogoutButtonVisible(),
            "Logout button not visible for user: " + username
        );
    }

    // Runs ONCE for every row in invalidLoginData
    // Currently 6 rows = runs 6 times automatically
    @Test(dataProvider = "invalidLoginData",
          dataProviderClass = LoginDataProvider.class,
          description = "Invalid credentials should show error message")
    public void testInvalidLogin(String username,
                                  String password,
                                  String expectedError) {
        System.out.println("Testing invalid login: " + username + " / " + password);

        loginPage.login(username, password);

        Assert.assertFalse(
            loginPage.isLoggedIn(),
            "Should NOT be logged in with: " + username
        );
        Assert.assertTrue(
            loginPage.getErrorMessage().contains(expectedError),
            "Expected error: " + expectedError +
            " but got: " + loginPage.getErrorMessage()
        );
    }
}