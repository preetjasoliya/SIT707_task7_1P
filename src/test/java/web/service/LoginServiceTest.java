package web.service;

import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginServiceTest {

    private static final String CHROME_DRIVER_PATH =
            "C:\\Users\\preet\\Downloads\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe";

    private static final String LOGIN_PAGE_PATH =
            "file:///C:/Users/preet/Downloads/7.1P-resources/pages/login.html";

    private static final String VALID_USERNAME = "preet";
    private static final String VALID_PASSWORD = "preet_pass";
    private static final String VALID_DOB = "2003-11-19";

    private void waitForSeconds(int seconds) {
        try {
            Thread.sleep(seconds * 1000L);
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
        }
    }

    private void performLoginAndCheckTitle(
            String username,
            String password,
            String dob,
            String expectedTitle
    ) {
        System.setProperty("webdriver.chrome.driver", CHROME_DRIVER_PATH);

        WebDriver driver = new ChromeDriver();

        try {
            driver.navigate().to(LOGIN_PAGE_PATH);
            waitForSeconds(2);

            WebElement usernameInput = driver.findElement(By.id("username"));
            usernameInput.clear();
            usernameInput.sendKeys(username);

            WebElement passwordInput = driver.findElement(By.id("passwd"));
            passwordInput.clear();
            passwordInput.sendKeys(password);

            WebElement dobInput = driver.findElement(By.id("dob"));
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].value = arguments[1];",
                    dobInput,
                    dob
            );

            WebElement submitButton = driver.findElement(By.cssSelector("[type='submit']"));
            submitButton.submit();

            waitForSeconds(2);

            String actualTitle = driver.getTitle();
            System.out.println("Expected title: " + expectedTitle + ", Actual title: " + actualTitle);

            Assert.assertEquals(expectedTitle, actualTitle);

        } finally {
            driver.quit();
        }
    }

    @Test
    public void shouldShowSuccessForValidLogin() {
        performLoginAndCheckTitle(VALID_USERNAME, VALID_PASSWORD, VALID_DOB, "success");
    }

    @Test
    public void shouldShowFailForWrongUsername() {
        performLoginAndCheckTitle("wrong_user", VALID_PASSWORD, VALID_DOB, "fail");
    }

    @Test
    public void shouldShowFailForWrongPassword() {
        performLoginAndCheckTitle(VALID_USERNAME, "wrong_password", VALID_DOB, "fail");
    }

    @Test
    public void shouldShowFailForWrongDob() {
        performLoginAndCheckTitle(VALID_USERNAME, VALID_PASSWORD, "2000-01-01", "fail");
    }

    @Test
    public void shouldShowFailForEmptyUsername() {
        performLoginAndCheckTitle("", VALID_PASSWORD, VALID_DOB, "fail");
    }

    @Test
    public void shouldShowFailForEmptyPassword() {
        performLoginAndCheckTitle(VALID_USERNAME, "", VALID_DOB, "fail");
    }
}