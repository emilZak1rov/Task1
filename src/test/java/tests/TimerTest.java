package tests;

import filereader.ResourceProvider;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageobjects.LoginPage;
import pageobjects.MainPage;
import utils.LogUtils;

import java.time.LocalTime;

public class TimerTest extends BaseTest {
    @Test
    public void test() {
        MainPage mainPage = new MainPage();
        LoginPage loginPage = new LoginPage();
        LocalTime expectedTime = LocalTime.parse(ResourceProvider.getData().timerTestModel.expectedTime);

        LogUtils.logInfo("1. Перейти на домашнюю страницу.");
        Assert.assertTrue(mainPage.state().isDisplayed(), "Домашняя страница не открылась");
        LogUtils.logInfo("Открылась домашняя страница.");

        LogUtils.logInfo("2. Кликнуть по ссылке (в тексте \"Please click HERE to GO to the next page\") для перехода на следующую страницу.");
        mainPage.goNext();
        Assert.assertTrue(loginPage.state().isDisplayed(), "Страница логина не открылась");
        LogUtils.logInfo("Открылась карточка \"1\".");

        Assert.assertEquals(LocalTime.parse(loginPage.getTime()), expectedTime, "Таймер не начал свою работу с указанного времени");
        LogUtils.logInfo("Таймер начинает свою работу с " + expectedTime);
    }
}
