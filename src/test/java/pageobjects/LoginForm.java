package pageobjects;

import aquality.selenium.elements.interfaces.ICheckBox;
import aquality.selenium.elements.interfaces.ITextBox;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;

public class LoginForm extends Form {
    ITextBox password = getElementFactory().getTextBox(By.xpath("//input[contains(@placeholder,'Password')]"),
            "passwordBox");
    ITextBox email = getElementFactory().getTextBox(By.xpath("//input[contains(@placeholder,'email')]"),
            "emailBox");
    ITextBox domain = getElementFactory().getTextBox(By.xpath("//input[contains(@placeholder,'Domain')]"),
            "emailBox");
    ICheckBox terms = getElementFactory().getCheckBox(By.className("checkbox__box"), "terms");


    public LoginForm() {
        super(By.className("login-form__section"), "Login");
    }

    public void InputPassword(String password) {
        this.password.clearAndType(password);
    }

    public void InputEmail(String email) {
        this.email.clearAndType(email);
    }

    public void InputDomain(String domain) {
        this.domain.clearAndType(domain);
    }

    public void SelectDot(String dot) {

    }

    public void AcceptTerms() {
        terms.click();
    }
}
