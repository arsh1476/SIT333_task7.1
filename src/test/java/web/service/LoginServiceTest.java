package web.service;

import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LoginServiceTest {

    private void sleep(long sec) {
        try {
            Thread.sleep(sec * 1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    private WebDriver openLoginPage() {

        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        driver.navigate().to(
                "");

        sleep(2);

        return driver;
    }

    private void enterLoginDetails(WebDriver driver,
                                   String username,
                                   String password,
                                   String dob) {

        WebElement ele = driver.findElement(By.id("username"));
        ele.clear();
        ele.sendKeys(username);

        ele = driver.findElement(By.id("passwd"));
        ele.clear();
        ele.sendKeys(password);

        ele = driver.findElement(By.id("dob"));
        ele.clear();
        ele.sendKeys(dob);

        ele = driver.findElement(By.cssSelector("[type=submit]"));
        ele.submit();

        sleep(2);
    }

    // Test 1 - Valid Login
    @Test
    public void testLoginSuccess() {

        WebDriver driver = openLoginPage();

        enterLoginDetails(
                driver,
                "ahsan",
                "ahsan_pass",
                "2000-01-01");

        String title = driver.getTitle();

        Assert.assertEquals("success", title);

        driver.close();
    }

    // Test 2 - Wrong Username
    @Test
    public void testLoginWrongUsername() {

        WebDriver driver = openLoginPage();

        enterLoginDetails(
                driver,
                "wrong_user",
                "ahsan_pass",
                "2000-01-01");

        String title = driver.getTitle();

        Assert.assertEquals("fail", title);

        driver.close();
    }

    // Test 3 - Wrong Password
    @Test
    public void testLoginWrongPassword() {

        WebDriver driver = openLoginPage();

        enterLoginDetails(
                driver,
                "ahsan",
                "wrong_pass",
                "2000-01-01");

        String title = driver.getTitle();

        Assert.assertEquals("fail", title);

        driver.close();
    }


    // Test 5 - Empty Fields
    @Test
    public void testLoginEmptyFields() {

        WebDriver driver = openLoginPage();

        enterLoginDetails(
                driver,
                "",
                "",
                "");

        String title = driver.getTitle();

        Assert.assertEquals("fail", title);

        driver.close();
    }
}