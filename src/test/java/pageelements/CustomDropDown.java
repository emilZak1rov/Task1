package pageelements;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.elements.ElementType;
import aquality.selenium.elements.interfaces.IElement;
import org.openqa.selenium.By;

public class CustomDropDown {
    private IElement dropdown;
    private String name;

    public CustomDropDown(By locator, String name) {
        this.dropdown = AqualityServices.getElementFactory().getLabel(locator, name);
        this.name = name;
    }

    public void clickByValue(String value) {
        dropdown.click();
        By optionLocator = By.xpath(String.format(
                ".//*[text()='%s']",
                value
        ));
        IElement option = dropdown.findChildElement(optionLocator, ElementType.LABEL);
        option.click();
    }
}