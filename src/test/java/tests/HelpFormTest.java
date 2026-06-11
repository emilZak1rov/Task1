package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageobjects.LoginPage;
import pageobjects.MainPage;
import utils.LogUtils;

public class HelpFormTest extends BaseTest {
    @Test
    public void test() {
        MainPage mainPage = new MainPage();
        LoginPage loginPage = new LoginPage();

        LogUtils.logInfo("1. Перейти на домашнюю страницу.");
        Assert.assertTrue(mainPage.state().isDisplayed(), "Домашняя страница не открылась");
        LogUtils.logInfo("Открылась домашняя страница.");

        LogUtils.logInfo("2. Кликнуть по ссылке (в тексте \"Please click HERE to GO to the next page\") для перехода на следующую страницу.");
        mainPage.goNext();
        Assert.assertTrue(loginPage.state().isDisplayed(), "Страница логина не открылась");
        LogUtils.logInfo("Открылась карточка \"1\".");

        LogUtils.logInfo("3. Скрыть форму помощи.");
        loginPage.helpForm.hideHelp();
        loginPage.helpForm.waitHelpClosed();
        Assert.assertFalse(loginPage.helpForm.isHelpFormOpen(), "Форма помощи не скрыта");
        LogUtils.logInfo("Форма помощи скрыта.");
    }
}
