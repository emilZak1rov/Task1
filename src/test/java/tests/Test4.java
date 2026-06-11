package tests;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.browser.Browser;
import filereader.ResourceProvider;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageobjects.LoginPage;
import pageobjects.MainPage;
import utils.LogUtils;

import java.time.LocalTime;

public class Test4 extends BaseTest {
    @Test
    public void test() {
        Browser browser = AqualityServices.getBrowser();
        MainPage mainPage = new MainPage();
        LoginPage loginPage = new LoginPage();
        LocalTime expectedTime = LocalTime.parse(ResourceProvider.getData().test4.expectedTime);

        LogUtils.logInfo("1. Перейти на домашнюю страницу.");
        browser.goTo("https://userinyerface.com/");
        browser.waitForPageToLoad();
        Assert.assertTrue(mainPage.state().isDisplayed());
        LogUtils.logInfo("Открылась домашняя страница.");
        LogUtils.logInfo("2. Кликнуть по ссылке (в тексте \"Please click HERE to GO to the next page\") для перехода на следующую страницу.");
        mainPage.clickLink();
        Assert.assertTrue(loginPage.state().isDisplayed());
        LogUtils.logInfo("Открылась карточка \"1\".");
        Assert.assertEquals(LocalTime.parse(loginPage.getTime()), expectedTime);
        LogUtils.logInfo("Таймер начинает свою работу с " + expectedTime);
    }
}
