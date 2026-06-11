package tests.inputdatatest;

import filereader.FileDataReader;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pageobjects.AvatarAndInterestsPage;
import pageobjects.LoginPage;
import pageobjects.MainPage;
import pageobjects.PersonalPage;
import tests.BaseTest;
import utils.LogUtils;
import utils.RandomString;
import utils.WinDialogBox;

import java.awt.*;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import static utils.RandomString.*;

public class InputDataTest extends BaseTest {
    @DataProvider(name = "inputDataTestModel")
    public Object[][] getTimerData() {
        InputDataTestModel dataModel = FileDataReader.readAndParse("src/test/java/tests/inputdatatest/inputDataTest.json", InputDataTestModel.class);
        return new Object[][]{
                {dataModel}
        };
    }

    @Test(dataProvider = "inputDataTestModel")
    public void test(InputDataTestModel dataTestModel) throws AWTException {
        MainPage mainPage = new MainPage();
        LoginPage loginPage = new LoginPage();
        AvatarAndInterestsPage avatarAndInterestsPage = new AvatarAndInterestsPage();
        PersonalPage personalPage = new PersonalPage();

        String email = generateLowerCaseString(5, 5);
        String password = generate(createPasswordRules(email), 10, 11, 10);
        String dot = dataTestModel.dot;
        String domain = generateLowerCaseString(5, 5);
        String imagePath = Paths.get(dataTestModel.imagePath).toAbsolutePath().toString();


        LogUtils.logInfo("1. Перейти на домашнюю страницу.");
        Assert.assertTrue(mainPage.state().isDisplayed(), "Домашняя страница не открылась");
        LogUtils.logInfo("Открылась домашняя страница.");

        LogUtils.logInfo("2. Кликнуть по ссылке (в тексте \"Please click HERE to GO to the next page\") для перехода на следующую страницу.");
        mainPage.goNext();
        Assert.assertTrue(loginPage.state().isDisplayed(), "Страница логина не открылась");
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

        Assert.assertTrue(avatarAndInterestsPage.state().isDisplayed(), "Страница аватара не открылась");
        LogUtils.logInfo("Открылась карточка \"2\".");

        avatarAndInterestsPage.unSelectAll();
        avatarAndInterestsPage.selectInterests(dataTestModel.interests);
        LogUtils.logInfo("4. Выбрали случайные интересы");

        avatarAndInterestsPage.clickUploadImage();
        avatarAndInterestsPage.waitForBrowserLostFocus();
        WinDialogBox.input(imagePath);
        LogUtils.logInfo("4. Загрузили Изображение");

        avatarAndInterestsPage.clickNext();
        LogUtils.logInfo("4. Нажали кнопку Next");

        Assert.assertTrue(personalPage.state().waitForDisplayed(), "Страница personal не открылась");
        LogUtils.logInfo("Открылась карточка \"3\".");
    }

    private static List<RandomString.Rule> createPasswordRules(String email) {
        ArrayList<RandomString.Rule> rules = new ArrayList<>();

        rules.add(new RandomString.Rule(
                s -> s.length() >= 10,
                UPPERCASE + LOWERCASE + DIGITS
        ));

        rules.add(new RandomString.Rule(
                s -> s.chars().anyMatch(Character::isUpperCase),
                UPPERCASE
        ));

        rules.add(new RandomString.Rule(
                s -> s.chars().anyMatch(Character::isDigit),
                DIGITS
        ));

        if (email != null && !email.isEmpty()) {
            String emailLetters = email.replaceAll("[^a-zA-Z]", "");
            if (!emailLetters.isEmpty()) {
                rules.add(new RandomString.Rule(
                        s -> s.chars().anyMatch(ch -> emailLetters.indexOf(ch) >= 0),
                        emailLetters
                ));
            }
        }

        return rules;
    }
}
