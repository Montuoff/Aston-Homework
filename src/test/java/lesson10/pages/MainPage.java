package lesson10.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class MainPage extends BasePage {

    private static final String URL = "https://moskva.mts.ru/personal";

    // Блок ищем по тексту заголовка: атрибуты _ngcontent-* меняются при каждой сборке сайта
    private static final String BLOCK =
            "//section[contains(@class,'mm-web-categories')][.//h2[.//span[text()='Самое нужное']]]";

    private final By blockTitle = By.xpath(BLOCK + "//h2/span[contains(@class,'text_desktop')]");
    private final By serviceCards = By.xpath(
            BLOCK + "//div[contains(concat(' ',@class,' '),' mm-web-category-card ')]");
    private final By cardIcon = By.cssSelector("img.mm-web-image__img, img.svg-img");
    private final By esimLink = By.xpath(BLOCK + "//a[@href='/personal/sim-to-esim-page']");
    private final By searchButton = By.cssSelector("div.header-search__btn");

    private MainPage(WebDriver driver) {
        super(driver);
    }

    public static MainPage open(WebDriver driver) {
        driver.get(URL);
        return new MainPage(driver);
    }

    public String getBlockTitle() {
        WebElement title = waiting().until(ExpectedConditions.visibilityOfElementLocated(blockTitle));
        scrollTo(title);
        return title.getText().trim();
    }

    public List<WebElement> getServiceCards(int expectedCount) {
        return waiting().until(ExpectedConditions.numberOfElementsToBe(serviceCards, expectedCount));
    }

    public String getCardName(WebElement card) {
        return card.getAttribute("title");
    }

    public boolean isCardIconDisplayed(WebElement card) {
        scrollTo(card);
        WebElement icon = card.findElement(cardIcon);
        // Иконки грузятся лениво, поэтому ждём загрузки картинки
        waiting().withMessage("Не загрузилась иконка: " + getCardName(card))
                .until(d -> isImageLoaded(icon));
        return icon.isDisplayed();
    }

    public EsimPage clickEsimCard() {
        WebElement link = waiting().until(ExpectedConditions.presenceOfElementLocated(esimLink));
        scrollTo(link);
        String mainWindow = driver.getWindowHandle();

        waiting().until(ExpectedConditions.elementToBeClickable(link)).click();

        // Ссылка с target="_blank", поэтому переключаемся на новую вкладку
        waiting().until(ExpectedConditions.numberOfWindowsToBe(2));
        driver.getWindowHandles().stream()
                .filter(handle -> !handle.equals(mainWindow))
                .findFirst()
                .ifPresent(handle -> driver.switchTo().window(handle));
        return new EsimPage(driver);
    }

    public SearchModal search(String query) {
        // Открываем поиск и печатаем в поле, где стоит курсор, пока текст в нём не появится.
        // Подсказку о выборе региона убираем, чтобы она не перекрывала кнопку
        waiting().ignoring(ElementClickInterceptedException.class)
                .ignoring(StaleElementReferenceException.class)
                .ignoring(ElementNotInteractableException.class)
                .withMessage("Не удалось ввести текст в поле поиска")
                .until(d -> {
                    WebElement field = d.switchTo().activeElement();
                    if (!field.getTagName().equals("input") && !field.getTagName().equals("textarea")) {
                        executeScript(
                                "document.querySelectorAll('.tooltip-location__wrapper').forEach(e => e.remove());");
                        d.findElement(searchButton).click();
                        return false;
                    }
                    if (query.equals(field.getDomProperty("value"))) {
                        return true;
                    }
                    field.clear();
                    field.sendKeys(query);
                    return false;
                });
        return new SearchModal(driver);
    }

    private boolean isImageLoaded(WebElement image) {
        return (boolean) executeScript(
                "return arguments[0].complete && arguments[0].naturalWidth > 0;", image);
    }
}
