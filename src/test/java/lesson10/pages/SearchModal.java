package lesson10.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;

/** Окно поиска с результатами. */
public class SearchModal extends BasePage {

    private final By foundServices = By.cssSelector(
            "mm-web-search-modal div.mts-search-results-group_service");

    SearchModal(WebDriver driver) {
        super(driver);
    }

    public boolean hasService(String serviceName) {
        // Результаты подгружаются по мере ввода; неразрывные пробелы заменяем на обычные
        return waiting()
                .ignoring(StaleElementReferenceException.class)
                .withMessage("Услуга не найдена в результатах поиска: " + serviceName)
                .until(d -> d.findElements(foundServices).stream()
                        .anyMatch(group -> group.getText()
                                .replace('\u00a0', ' ')
                                .contains(serviceName)));
    }
}
