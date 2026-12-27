package lesson10;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import lesson10.pages.MainPage;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MtsMainPageTest {

    private WebDriver driver;
    private MainPage mainPage;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        mainPage = MainPage.open(driver);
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
        assertEquals("Самое нужное", mainPage.getBlockTitle());
    }

    @Test
    @DisplayName("У всех услуг блока отображаются иконки")
    void allIconsAreDisplayed() {
        mainPage.getBlockTitle();
        List<WebElement> cards = mainPage.getServiceCards(6);

        assertAll(cards.stream().map(card -> () -> {
            assertTrue(mainPage.isCardIconDisplayed(card),
                    "Не видна иконка: " + mainPage.getCardName(card));
        }));
    }

    @Test
    @DisplayName("Карточка «Перейти на eSIM» открывает страницу eSIM")
    void esimCardOpensEsimPage() {
        assertTrue(mainPage.clickEsimCard().isOpened());
    }

    @Test
    @DisplayName("Поиск «Безлимиты» находит услугу «Безлимит на такси за границей»")
    void searchFindsTaxiService() {
        assertTrue(mainPage.search("Безлимиты").hasService("Безлимит на такси за границей"));
    }
}
