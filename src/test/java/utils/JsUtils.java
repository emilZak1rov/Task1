package utils;

import aquality.selenium.browser.AqualityServices;

public class JsUtils {
    private JsUtils() {
    }

    public static Boolean hasFocus() {
        return (Boolean) AqualityServices.getBrowser().executeScript("return document.hasFocus();");
    }
}
