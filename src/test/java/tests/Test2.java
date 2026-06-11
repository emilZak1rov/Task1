package tests;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.browser.Browser;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageobjects.LoginPage;
import pageobjects.MainPage;
import utils.LogUtils;

public class Test2 extends BaseTest {
    @Test
    public void test() {
        Browser browser = AqualityServices.getBrowser();
        MainPage mainPage = new MainPage();
        LoginPage loginPage = new LoginPage();

        LogUtils.logInfo("1. Перейти на домашнюю страницу.");
        browser.goTo("https://userinyerface.com/");
        browser.waitForPageToLoad();
        Assert.assertTrue(mainPage.state().isDisplayed());
        LogUtils.logInfo("Открылась домашняя страница.");
        LogUtils.logInfo("2. Кликнуть по ссылке (в тексте \"Please click HERE to GO to the next page\") для перехода на следующую страницу.");
        mainPage.clickLink();
        Assert.assertTrue(loginPage.state().isDisplayed());
        LogUtils.logInfo("Открылась карточка \"1\".");
        LogUtils.logInfo("3. Скрыть форму помощи.");
        loginPage.helpForm.hideHelp();
        loginPage.helpForm.waitHelpClosed();
        Assert.assertTrue(!loginPage.helpForm.isHelpFormOpen());
        LogUtils.logInfo("Форма помощи скрыта.");
    }
}
