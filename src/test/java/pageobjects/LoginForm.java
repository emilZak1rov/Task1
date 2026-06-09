package pageobjects;

import aquality.selenium.elements.interfaces.ICheckBox;
import aquality.selenium.elements.interfaces.ILink;
import aquality.selenium.elements.interfaces.ITextBox;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;
import pageelements.CustomDropDown;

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
}
