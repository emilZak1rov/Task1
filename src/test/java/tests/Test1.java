package tests;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.browser.Browser;
import filereader.ResourceProvider;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageobjects.AvatarAndInterestsPage;
import pageobjects.LoginPage;
import pageobjects.MainPage;
import pageobjects.PersonalPage;
import utils.LogUtils;
import utils.WinDialogBox;

import java.awt.*;

public class Test1 extends BaseTest {
    @Test
    public void test() throws AWTException {
        Browser browser = AqualityServices.getBrowser();
        MainPage mainPage = new MainPage();
        LoginPage loginPage = new LoginPage();
        AvatarAndInterestsPage avatarAndInterestsPage = new AvatarAndInterestsPage();
        PersonalPage personalPage = new PersonalPage();
        String password = ResourceProvider.getData().test1.password;
        String dot = ResourceProvider.getData().test1.dot;
        String domain = ResourceProvider.getData().test1.domain;
        String email = ResourceProvider.getData().test1.email;

        LogUtils.logInfo("1. Перейти на домашнюю страницу.");
        browser.goTo("https://userinyerface.com/");
        browser.waitForPageToLoad();
        Assert.assertTrue(mainPage.state().isDisplayed());
        LogUtils.logInfo("Открылась домашняя страница.");
        LogUtils.logInfo("2. Кликнуть по ссылке (в тексте \"Please click HERE to GO to the next page\") для перехода на следующую страницу.");
        mainPage.clickLink();
        Assert.assertTrue(loginPage.state().isDisplayed());
        LogUtils.logInfo("Открылась карточка \"1\".");
        loginPage.inputPassword(password);
        LogUtils.logInfo("3. Ввели пароль");
        loginPage.inputDomain(domain);
        LogUtils.logInfo("3. Ввели домэйн");
        loginPage.inputEmail(email);
        LogUtils.logInfo("3. Ввели email");
        loginPage.selectDot(dot);
        LogUtils.logInfo("3. Ввели dot");
        loginPage.acceptTerms();
        LogUtils.logInfo("3. Приняли условия пользования");
        loginPage.clickNext();
        LogUtils.logInfo("3. Нажали кнопку Next");
        Assert.assertTrue(avatarAndInterestsPage.state().isDisplayed());
        LogUtils.logInfo("Открылась карточка \"2\".");
        avatarAndInterestsPage.unSelectAll();
        avatarAndInterestsPage.selectInterests(ResourceProvider.getData().test1.interests);
        LogUtils.logInfo("4. Выбрали случайные интересы");
        avatarAndInterestsPage.clickUploadImage();
        avatarAndInterestsPage.waitForBrowserLostFocus();
        WinDialogBox.input(ResourceProvider.getData().test1.image);
        LogUtils.logInfo("4. Загрузили Изображение");
        avatarAndInterestsPage.clickNext();
        LogUtils.logInfo("4. Нажали кнопку Next");
        Assert.assertTrue(personalPage.state().waitForDisplayed());
        LogUtils.logInfo("Открылась карточка \"3\".");
    }
}
