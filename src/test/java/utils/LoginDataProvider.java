package utils;

import org.testng.annotations.DataProvider;

/**
 * LoginDataProvider - Supplies test data to test methods.
 *
 * WHY DATA PROVIDERS:
 * Instead of writing 10 separate test methods for 10 scenarios,
 * @DataProvider feeds data rows one by one into a single test method.
 * Same test runs 10 times with 10 different inputs automatically.
 */
public class LoginDataProvider {

    @DataProvider(name = "validLoginData")
    public static Object[][] validLoginData() {
        return new Object[][] {
            { "student", "Password123" }
        };
    }

    @DataProvider(name = "invalidLoginData")
    public static Object[][] invalidLoginData() {
        return new Object[][] {
            { "wronguser",  "Password123",  "Your username is invalid!" },
            { "student",    "wrongpass",    "Your password is invalid!" },
            { "",           "Password123",  "Your username is invalid!" },
            { "student",    "",             "Your password is invalid!" },
            { "admin",      "Password123",  "Your username is invalid!" },
            { "Student",    "Password123",  "Your username is invalid!" },
        };
    }
}