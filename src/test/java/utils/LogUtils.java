package utils;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.core.logging.Logger;

public class LogUtils {
    private static final Logger logger = AqualityServices.getLogger();

    private LogUtils() {
    }

    public static void logInfo(String str) {
        logger.info(str);
    }

    public static void logError(String str) {
        logger.error(str);
    }
}
