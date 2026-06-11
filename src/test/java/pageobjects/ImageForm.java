package pageobjects;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.elements.interfaces.ILabel;
import aquality.selenium.elements.interfaces.ILink;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;

import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.util.List;

public class ImageForm extends Form {
    private final ILabel unSelectAll = getElementFactory().getLabel(By.xpath("//label[@for='interest_unselectall']"),
            "unSelectAll");
    private final String format = "interest_";
    private final ILink upload = getElementFactory().getLink(By.className("avatar-and-interests__upload-button"),
            "upload");
    private final IButton next = getElementFactory().getButton(By.xpath("//button[text()='Next']"), "next");
    private final ILabel image = getElementFactory().getLabel(By.className("avatar-and-interests__avatar-image"), "image");

    public ImageForm() {
        super(By.className("avatar-and-interests-page"), "ImageForm");
    }

    public void selectInterests(List<String> strings) {
        unSelectAll.click();
        for (var str : strings) {
            var temp = String.format("//label[@for='%s%s']", format, str);
            ILabel select = getElementFactory().getLabel(By.xpath(temp),
                    "select");
            select.click();
        }
    }

    public void uploadImage(String str) throws AWTException {
        upload.click();
        AqualityServices.getConditionalWait().waitFor(() ->
                        !(Boolean) AqualityServices.getBrowser().executeScript("return document.hasFocus();"),
                "Окно Windows не появилось (браузер не потерял фокус)"
        );
        Robot robot = new Robot();
        StringSelection selection = new StringSelection(str);
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);
        image.state().waitForDisplayed();
    }

    public void clickNext() {
        next.state().waitForClickable();
        next.click();
    }
}
