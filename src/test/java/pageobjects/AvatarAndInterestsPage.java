package pageobjects;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.elements.interfaces.ILabel;
import aquality.selenium.elements.interfaces.ILink;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;
import utils.JsUtils;

import java.util.List;

public class AvatarAndInterestsPage extends Form {
    private final ILabel unSelectAll = getElementFactory().getLabel(By.xpath("//label[@for='interest_unselectall']"),
            "unSelectAll");
    private final ILink upload = getElementFactory().getLink(By.className("avatar-and-interests__upload-button"),
            "upload");
    private final IButton next = getElementFactory().getButton(By.xpath("//button[text()='Next']"), "next");

    private ILabel getInterestLabel(String interest) {
        var name = String.format("Interest '{%s}'", interest);
        var xpath = By.xpath(String.format("//label[@for='interest_%s']", interest));
        return getElementFactory().getLabel(xpath, name);
    }

    public AvatarAndInterestsPage() {
        super(By.className("avatar-and-interests-page"), "ImageForm");
    }

    public void unSelectAll() {
        unSelectAll.click();
    }

    public void selectInterests(List<String> interests) {
        for (var interest : interests) {
            getInterestLabel(interest).click();
        }
    }

    public Boolean waitForBrowserLostFocus() {
        return AqualityServices.getConditionalWait().waitFor(() ->
                        !JsUtils.hasFocus(),
                "Окно Windows не появилось (браузер не потерял фокус)"
        );
    }

    public void clickUploadImage() {
        upload.click();
    }

    public void clickNext() {
        next.state().waitForClickable();
        next.click();
    }
}
