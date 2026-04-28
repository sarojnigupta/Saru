package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class LoginPage {

    WebDriver driver;
    WaitUtils wait;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
    }

    // Correct locators for SauceDemo
    By username = By.xpath("(//input[@id='user-name'])[1]");
    By password = By.xpath("//input[@id='password']");
    By loginBtn = By.xpath("//input[@id='login-button']");

    public void login(String user, String pass) {
        wait.waitForVisibility(username).sendKeys("standard_user");
        wait.waitForVisibility(password).sendKeys("secret_sauce");
        wait.waitForClick(loginBtn).click();
    }
}