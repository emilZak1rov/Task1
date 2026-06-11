package utils;

import aquality.selenium.core.elements.interfaces.IElement;

import java.util.Arrays;
import java.util.List;

public class AttributeUtils {
    private AttributeUtils() {
    }

    public static List<String> getClasses(IElement element) {
        return Arrays.asList(element.getAttribute("class").split(" "));
    }

    public static Boolean containsClass(IElement element, String expectedClass) {
        return getClasses(element).contains(expectedClass);
    }
}
