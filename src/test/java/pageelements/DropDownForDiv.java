package pageelements;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.elements.ElementType;
import aquality.selenium.elements.interfaces.IElement;
import org.openqa.selenium.By;

public class DropDownForDiv {
    private final IElement dropdown;

    public DropDownForDiv(By locator, String name) {
        this.dropdown = AqualityServices.getElementFactory().getLabel(locator, name);
    }

    public void click() {
        dropdown.click();
    }

    private IElement getOption(String value) {
        By optionLocator = By.xpath(String.format(
                ".//*[text()='%s']",
                value
        ));
        return dropdown.findChildElement(optionLocator, ElementType.LABEL);
    }

    public void clickByValue(String value) {
        click();
        getOption(value).click();
    }
}