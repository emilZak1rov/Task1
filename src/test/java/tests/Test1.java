package tests;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.browser.Browser;
import filereader.ResourceProvider;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageobjects.ImageForm;
import pageobjects.LoginForm;
import pageobjects.MainForm;
import pageobjects.PersonalForm;

import java.awt.*;

public class Test1 extends BaseTest {
    @Test
    public void test() throws AWTException {
        Browser browser = AqualityServices.getBrowser();
        MainForm mainForm = new MainForm();
        LoginForm loginForm = new LoginForm();
        ImageForm imageForm = new ImageForm();
        PersonalForm personalForm = new PersonalForm();
        String password = ResourceProvider.getData().test1.password;
        String dot = ResourceProvider.getData().test1.dot;
        String domain = ResourceProvider.getData().test1.domain;
        String email = ResourceProvider.getData().test1.email;

        browser.goTo("https://userinyerface.com/");
        browser.waitForPageToLoad();
        Assert.assertTrue(mainForm.state().isDisplayed());
        mainForm.clickLink();
        Assert.assertTrue(loginForm.state().isDisplayed());
        loginForm.inputPassword(password);
        loginForm.inputDomain(domain);
        loginForm.inputEmail(email);
        loginForm.selectDot(dot);
        loginForm.acceptTerms();
        loginForm.clickNext();
        Assert.assertTrue(imageForm.state().isDisplayed());
        imageForm.selectInterests(ResourceProvider.getData().test1.interests);
        imageForm.uploadImage(ResourceProvider.getData().test1.image);
        imageForm.clickNext();
        Assert.assertTrue(personalForm.state().waitForDisplayed());
    }
}
