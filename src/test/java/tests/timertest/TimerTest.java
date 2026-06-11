package tests.timertest;

import filereader.FileDataReader;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pageobjects.LoginPage;
import pageobjects.MainPage;
import tests.BaseTest;
import utils.LogUtils;

public class TimerTest extends BaseTest {
    @DataProvider(name = "timerTestDataModel")
    public Object[][] getTimerData() {
        TimerTestDataModel dataModel = FileDataReader.readAndParse("src/test/java/tests/timertest/timerTestData.json", TimerTestDataModel.class);
        return new Object[][]{
                {dataModel.expectedTime}
        };
    }

    @Test(dataProvider = "timerTestDataModel")
    public void test(String expectedTime) {
        MainPage mainPage = new MainPage();
        LoginPage loginPage = new LoginPage();

        LogUtils.logInfo("1. Перейти на домашнюю страницу.");
        Assert.assertTrue(mainPage.state().isDisplayed(), "Домашняя страница не открылась");
        LogUtils.logInfo("Открылась домашняя страница.");

        LogUtils.logInfo("2. Кликнуть по ссылке (в тексте \"Please click HERE to GO to the next page\") для перехода на следующую страницу.");
        mainPage.goNext();
        Assert.assertTrue(loginPage.state().isDisplayed(), "Страница логина не открылась");
        LogUtils.logInfo("Открылась карточка \"1\".");

        Assert.assertEquals(loginPage.getTime(), expectedTime, "Таймер не начал свою работу с указанного времени");
        LogUtils.logInfo("Таймер начинает свою работу с " + expectedTime);
    }
}
