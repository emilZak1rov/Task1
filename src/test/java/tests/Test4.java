package tests;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.browser.Browser;
import filereader.ResourceProvider;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageobjects.LoginForm;
import pageobjects.MainForm;
import utils.LogUtils;

import java.time.LocalTime;

public class Test4 extends BaseTest {
    @Test
    public void test() {
        Browser browser = AqualityServices.getBrowser();
        MainForm mainForm = new MainForm();
        LoginForm loginForm = new LoginForm();
        LocalTime expectedTime = LocalTime.parse(ResourceProvider.getData().test4.expectedTime);

        LogUtils.logInfo("1. Перейти на домашнюю страницу.");
        browser.goTo("https://userinyerface.com/");
        browser.waitForPageToLoad();
        Assert.assertTrue(mainForm.state().isDisplayed());
        LogUtils.logInfo("Открылась домашняя страница.");
        LogUtils.logInfo("2. Кликнуть по ссылке (в тексте \"Please click HERE to GO to the next page\") для перехода на следующую страницу.");
        mainForm.clickLink();
        Assert.assertTrue(loginForm.state().isDisplayed());
        LogUtils.logInfo("Открылась карточка \"1\".");
        Assert.assertTrue(expectedTime.equals(loginForm.getTime()));
        LogUtils.logInfo("Таймер начинает свою работу с " + expectedTime);
    }
}
