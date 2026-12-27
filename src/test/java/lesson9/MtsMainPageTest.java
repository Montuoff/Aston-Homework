import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MtsMainPageTest {

    private static final String URL = "https://moskva.mts.ru/personal";

    // Блок ищем по тексту заголовка: атрибуты _ngcontent-* меняются при каждой сборке сайта
    private static final String BLOCK =
            "//section[contains(@class,'mm-web-categories')][.//h2[.//span[text()='Самое нужное']]]";

    private static final By TITLE = By.xpath(BLOCK + "//h2/span[contains(@class,'text_desktop')]");
    private static final By CARDS = By.xpath(
            BLOCK + "//div[contains(concat(' ',@class,' '),' mm-web-category-card ')]");
    private static final By ICON = By.cssSelector("img.mm-web-image__img, img.svg-img");
    private static final By ESIM_LINK = By.xpath(BLOCK + "//a[@href='/personal/sim-to-esim-page']");

    private static final By SEARCH_BUTTON = By.cssSelector("div.header-search__btn");
    private static final By FOUND_SERVICES = By.cssSelector(
            "mm-web-search-modal div.mts-search-results-group_service");

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.get(URL);
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @DisplayName("Заголовок блока - «Самое нужное»")
    void blockHasTitle() {
        WebElement title = wait.until(ExpectedConditions.visibilityOfElementLocated(TITLE));
        scrollTo(title);

        assertEquals("Самое нужное", title.getText().trim());
    }

    @Test
    @DisplayName("У всех услуг блока отображаются иконки")
    void allIconsAreDisplayed() {
        scrollTo(wait.until(ExpectedConditions.visibilityOfElementLocated(TITLE)));
        List<WebElement> cards = wait.until(
                ExpectedConditions.numberOfElementsToBe(CARDS, 6));

        assertAll(cards.stream().map(card -> () -> {
            scrollTo(card);
            String name = card.getAttribute("title");
            WebElement icon = card.findElement(ICON);
            // Иконки грузятся лениво; naturalWidth > 0 значит, что картинка действительно загрузилась
            wait.withMessage("Не загрузилась иконка: " + name).until(d -> (Boolean) js().executeScript(
                    "return arguments[0].complete && arguments[0].naturalWidth > 0;", icon));
            assertTrue(icon.isDisplayed(), "Не видна иконка: " + name);
        }));
    }

    @Test
    @DisplayName("Карточка «Перейти на eSIM» открывает страницу eSIM")
    void esimCardOpensEsimPage() {
        WebElement link = wait.until(ExpectedConditions.presenceOfElementLocated(ESIM_LINK));
        scrollTo(link);
        String mainWindow = driver.getWindowHandle();

        wait.until(ExpectedConditions.elementToBeClickable(link)).click();

        // Ссылка с target="_blank", поэтому переключаемся на новую вкладку
        wait.until(ExpectedConditions.numberOfWindowsToBe(2));
        driver.getWindowHandles().stream()
                .filter(handle -> !handle.equals(mainWindow))
                .findFirst()
                .ifPresent(handle -> driver.switchTo().window(handle));

        assertTrue(wait.until(ExpectedConditions.urlContains("/personal/sim-to-esim-page")));
    }

    @Test
    @DisplayName("Поиск «Безлимиты» находит услугу «Безлимит на такси за границей»")
    void searchFindsTaxiService() {
        // Открываем поиск и печатаем в поле, где стоит курсор, пока текст в нём не появится.
        // Подсказку о выборе региона убираем, чтобы она не перекрывала кнопку
        wait.ignoring(ElementClickInterceptedException.class)
                .ignoring(StaleElementReferenceException.class)
                .ignoring(ElementNotInteractableException.class)
                .withMessage("Не удалось ввести текст в поле поиска")
                .until(d -> {
                    WebElement field = d.switchTo().activeElement();
                    if (!field.getTagName().equals("input") && !field.getTagName().equals("textarea")) {
                        js().executeScript(
                                "document.querySelectorAll('.tooltip-location__wrapper').forEach(e => e.remove());");
                        d.findElement(SEARCH_BUTTON).click();
                        return false;
                    }
                    if ("Безлимиты".equals(field.getDomProperty("value"))) {
                        return true;
                    }
                    field.clear();
                    field.sendKeys("Безлимиты");
                    return false;
                });

        // Результаты подгружаются по мере ввода; неразрывные пробелы заменяем на обычные
        boolean found = wait
                .ignoring(StaleElementReferenceException.class)
                .withMessage("Услуга не найдена в результатах поиска")
                .until(d -> d.findElements(FOUND_SERVICES).stream()
                        .anyMatch(group -> group.getText()
                                .replace('\u00a0', ' ')
                                .contains("Безлимит на такси за границей")));

        assertTrue(found);
    }

    private void scrollTo(WebElement element) {
        js().executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
    }

    private JavascriptExecutor js() {
        return (JavascriptExecutor) driver;
    }
}