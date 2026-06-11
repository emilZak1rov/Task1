package pageobjects;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;
import utils.AttributeUtils;

public class HelpForm extends Form {
    private static final int HIDDEN_HEIGHT = 10;
    private static final String EXPECTED_CLASS = "is-hidden";
    private final IButton sendToBottom = getElementFactory().getButton(By.xpath("//button[contains(@class,'help-form__send-to-bottom-button')]"),
            "sendToBottom");

    public HelpForm() {
        super(By.xpath("//*[@class='help-form' or @class='help-form is-hidden']"),
                "helpForm");
    }

    public void hideHelp() {
        sendToBottom.click();
    }

    public Boolean waitHelpClosed() {
        return AqualityServices.getConditionalWait().waitFor(() -> {
            int currentHeight = super.getFormLabel().getElement().getRect().getHeight();
            return currentHeight == HIDDEN_HEIGHT;
        });
    }

    public boolean isHelpFormOpen() {
        return !AttributeUtils.containsClass(super.getFormLabel(), EXPECTED_CLASS);
    }
}
