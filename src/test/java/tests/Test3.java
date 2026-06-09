package tests;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.browser.Browser;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageobjects.LoginForm;
import pageobjects.MainForm;
import utils.LogUtils;

public class Test3 extends BaseTest {
    @Test
    public void test() {
        Browser browser = AqualityServices.getBrowser();
        MainForm mainForm = new MainForm();
        LoginForm loginForm = new LoginForm();

        LogUtils.logInfo("1. Перейти на домашнюю страницу.");
        browser.goTo("https://userinyerface.com/");
        browser.waitForPageToLoad();
        Assert.assertTrue(mainForm.state().isDisplayed());
        LogUtils.logInfo("Открылась домашняя страница.");
        LogUtils.logInfo("2. Кликнуть по ссылке (в тексте \"Please click HERE to GO to the next page\") для перехода на следующую страницу.");
        mainForm.clickLink();
        Assert.assertTrue(loginForm.state().isDisplayed());
        LogUtils.logInfo("Открылась карточка \"1\".");
        LogUtils.logInfo("3. Принять cookies.");
        loginForm.acceptCookies();
        Assert.assertTrue(!loginForm.isCookiesFormOpen());
        LogUtils.logInfo("Форма закрылась.");
    }
}
