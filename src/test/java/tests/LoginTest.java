package tests;

import base.BaseTest;
import pages.LoginPage;
import pages.HomePage;

public class LoginTest extends BaseTest {

    public static void main(String[] args) {

        BaseTest base = new BaseTest();

        base.setup();  // ✅ MUST call this first

        LoginPage loginPage = new LoginPage(driver);  // now driver is NOT null
        loginPage.login("standard_user", "secret_sauce");

        HomePage homePage = new HomePage(driver);
        String text = homePage.getTitleText();

        System.out.println("Page Title: " + text);

        if(text.contains("Products")) {
            System.out.println("✅ Login Successful");
        } else {
            System.out.println("❌ Login Failed");
        }

        //base.tearDown();
    }
}
