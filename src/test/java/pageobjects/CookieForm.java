package pageobjects;

import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;

public class CookieForm extends Form {
    private final IButton yesCookies = getElementFactory().getButton(By.xpath("//*[contains(@class,'button--transparent')]"), "yesCookies");

    public CookieForm() {
        super(By.className("cookies"), "CookieForm");
    }

    public void acceptCookie() {
        super.state().waitForDisplayed();
        yesCookies.click();
    }
}
