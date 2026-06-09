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
import utils.LogUtils;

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

        LogUtils.logInfo("1. Перейти на домашнюю страницу.");
        browser.goTo("https://userinyerface.com/");
        browser.waitForPageToLoad();
        Assert.assertTrue(mainForm.state().isDisplayed());
        LogUtils.logInfo("Открылась домашняя страница.");
        LogUtils.logInfo("2. Кликнуть по ссылке (в тексте \"Please click HERE to GO to the next page\") для перехода на следующую страницу.");
        mainForm.clickLink();
        Assert.assertTrue(loginForm.state().isDisplayed());
        LogUtils.logInfo("Открылась карточка \"1\".");
        loginForm.inputPassword(password);
        LogUtils.logInfo("3. Ввели пароль");
        loginForm.inputDomain(domain);
        LogUtils.logInfo("3. Ввели домэйн");
        loginForm.inputEmail(email);
        LogUtils.logInfo("3. Ввели email");
        loginForm.selectDot(dot);
        LogUtils.logInfo("3. Ввели dot");
        loginForm.acceptTerms();
        LogUtils.logInfo("3. Приняли условия пользования");
        loginForm.clickNext();
        LogUtils.logInfo("3. Нажали кнопку Next");
        Assert.assertTrue(imageForm.state().isDisplayed());
        LogUtils.logInfo("Открылась карточка \"2\".");
        imageForm.selectInterests(ResourceProvider.getData().test1.interests);
        LogUtils.logInfo("4. Выбрали случайные интересы");
        imageForm.uploadImage(ResourceProvider.getData().test1.image);
        LogUtils.logInfo("4. Загрузили Изображение");
        imageForm.clickNext();
        LogUtils.logInfo("4. Нажали кнопку Next");
        Assert.assertTrue(personalForm.state().waitForDisplayed());
        LogUtils.logInfo("Открылась карточка \"3\".");
    }
}
