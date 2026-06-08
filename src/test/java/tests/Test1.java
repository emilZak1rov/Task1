package tests;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.browser.Browser;
import filereader.ResourceProvider;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageobjects.LoginForm;
import pageobjects.MainForm;

public class Test1 extends BaseTest {
    @Test
    public void test() {
        Browser browser = AqualityServices.getBrowser();
        MainForm mainForm = new MainForm();
        LoginForm loginForm = new LoginForm();
        String password = ResourceProvider.getData().test1.password;
        String dot = ResourceProvider.getData().test1.dot;
        String domain = ResourceProvider.getData().test1.domain;
        String email = ResourceProvider.getData().test1.email;

        browser.goTo("https://userinyerface.com/");
        browser.waitForPageToLoad();
        Assert.assertTrue(mainForm.state().isDisplayed());
        mainForm.clickLink();
        Assert.assertTrue(loginForm.state().isDisplayed());
        loginForm.InputPassword(password);
        loginForm.InputDomain(domain);
        loginForm.InputEmail(email);
        loginForm.SelectDot(dot);
        loginForm.AcceptTerms();
    }
}
