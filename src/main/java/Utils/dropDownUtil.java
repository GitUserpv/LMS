package Utils;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import java.util.List;

public class dropDownUtil {

    /**
     * Select dropdown by visible text
     * @param element - dropdown WebElement
     * @param visibleText - text to select
     */
    public static void selectByVisibleText(WebElement element, String visibleText) {
        try {
            Select select = new Select(element);
            select.selectByVisibleText(visibleText);
            System.out.println("[INFO] Selected '" + visibleText + "' from dropdown.");
        } catch (Exception e) {
            System.err.println("[ERROR] Unable to select '" + visibleText + "' from dropdown: " + e.getMessage());
        }
    }

    /**
     * Select dropdown by value attribute
     * @param element - dropdown WebElement
     * @param value - value attribute to select
     */
    public static void selectByValue(WebElement element, String value) {
        try {
            Select select = new Select(element);
            select.selectByValue(value);
            System.out.println("[INFO] Selected value '" + value + "' from dropdown.");
        } catch (Exception e) {
            System.err.println("[ERROR] Unable to select value '" + value + "' from dropdown: " + e.getMessage());
        }
    }

    /**
     * Select dropdown by index
     * @param element - dropdown WebElement
     * @param index - index to select
     */
    public static void selectByIndex(WebElement element, int index) {
        try {
            Select select = new Select(element);
            select.selectByIndex(index);
            System.out.println("[INFO] Selected index '" + index + "' from dropdown.");
        } catch (Exception e) {
            System.err.println("[ERROR] Unable to select index '" + index + "' from dropdown: " + e.getMessage());
        }
    }

    /**
     * Get all options text from dropdown
     * @param element - dropdown WebElement
     * @return List of option texts
     */
    public static List<String> getAllOptionsText(WebElement element) {
        Select select = new Select(element);
        return select.getOptions().stream().map(WebElement::getText).toList();
    }

    /**
     * Check if dropdown allows multiple selections
     * @param element - dropdown WebElement
     * @return true if multiple, false otherwise
     */
    public static boolean isMultiple(WebElement element) {
        Select select = new Select(element);
        return select.isMultiple();
    }

}
