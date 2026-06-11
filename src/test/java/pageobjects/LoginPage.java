package pageobjects;

import aquality.selenium.elements.interfaces.ICheckBox;
import aquality.selenium.elements.interfaces.ILabel;
import aquality.selenium.elements.interfaces.ILink;
import aquality.selenium.elements.interfaces.ITextBox;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;
import pageelements.DropDownForDiv;

public class LoginPage extends Form {
    private ITextBox createInputByPlaceholder(String placeholder, String name) {
        String xpath = String.format("//input[contains(@placeholder,'%s')]", placeholder);
        return getElementFactory().getTextBox(By.xpath(xpath), name);
    }

    private final ITextBox password = createInputByPlaceholder("Password", "passwordBox");
    private final ITextBox email = createInputByPlaceholder("email", "emailBox");
    private final ITextBox domain = createInputByPlaceholder("Domain", "domainBox");
    private final ICheckBox terms = getElementFactory().getCheckBox(By.className("checkbox__box"), "terms");
    private final DropDownForDiv dropDown = new DropDownForDiv(By.className("dropdown--gray"), "dropdown");
    private final ILink next = getElementFactory().getLink(By.xpath("//a[text()='Next']"), "Next");
    public final HelpForm helpForm = new HelpForm();
    public final CookieForm cookieForm = new CookieForm();
    private final ILabel timer = getElementFactory().getLabel(By.xpath("//*[contains(@class,'timer--white')]"), "timer");


    public LoginPage() {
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

    public String getTime() {
        return timer.getText();
    }
}
