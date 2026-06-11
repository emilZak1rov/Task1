package pageobjects;

import aquality.selenium.elements.interfaces.ILink;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;

public class MainPage extends Form {
    private final ILink nextPage = getElementFactory().getLink(By.className("start__link"), "nextPageLink");

    public MainPage() {
        super(By.className("start"), "MainForm");
    }

    public void clickLink() {
        nextPage.click();
    }
}
