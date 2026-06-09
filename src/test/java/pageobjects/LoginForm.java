package pageobjects;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.elements.interfaces.*;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;
import pageelements.CustomDropDown;

import java.time.LocalTime;
import java.util.Arrays;

public class LoginForm extends Form {
    private ITextBox password = getElementFactory().getTextBox(By.xpath("//input[contains(@placeholder,'Password')]"),
            "passwordBox");
    private ITextBox email = getElementFactory().getTextBox(By.xpath("//input[contains(@placeholder,'email')]"),
            "emailBox");
    private ITextBox domain = getElementFactory().getTextBox(By.xpath("//input[contains(@placeholder,'Domain')]"),
            "emailBox");
    private ICheckBox terms = getElementFactory().getCheckBox(By.className("checkbox__box"), "terms");
    private CustomDropDown dropDown = new CustomDropDown(By.className("dropdown--gray"), "dropdown");
    private ILink next = getElementFactory().getLink(By.xpath("//a[text()='Next']"), "Next");
    private IButton help = getElementFactory().getButton(By.xpath("//button[contains(@class,'help-form__send-to-bottom-button')]"),
            "helpButton");
    private ILabel helpForm = getElementFactory().getLabel(By.xpath("//*[@class='help-form' or @class='help-form is-hidden']"),
            "helpForm");
    private final int hiddenHeight = 10;
    private ILabel cookies = getElementFactory().getLabel(By.className("cookies"), "cookies");
    private IButton yesCookies = getElementFactory().getButton(By.xpath("//*[contains(@class,'button--transparent')]"), "yesCookies");
    private ILabel timer = getElementFactory().getLabel(By.xpath("//*[contains(@class,'timer--white')]"), "timer");


    public LoginForm() {
        super(By.className("login-form__section"), "Login");
    }

    public void inputPassword(String password) {
        this.password.clearAndType(password);
    }

    public void inputEmail(String email) {
        this.email.clearAndType(email);
    }

    public void inputDomain(String domain) {
        this.domain.clearAndType(domain);
    }

    public void selectDot(String dot) {
        dropDown.clickByValue(dot);
    }

    public void acceptTerms() {
        terms.click();
    }

    public void clickNext() {
        next.clickAndWait();
    }

    public void hideHelp() {
        help.click();
        AqualityServices.getConditionalWait().waitFor(() -> {
            int currentHeight = helpForm.getElement().getRect().getHeight();
            return currentHeight == hiddenHeight;
        });
    }

    public boolean isHelpFormOpen() {
        return !Arrays.asList(helpForm.getAttribute("class").split(" ")).contains("is-hidden");
    }

    public void acceptCookies() {
        cookies.state().waitForDisplayed();
        yesCookies.click();
    }

    public boolean isCookiesFormOpen() {
        return cookies.state().isDisplayed();
    }

    public LocalTime getTime() {
        return LocalTime.parse(timer.getText());
    }
}
