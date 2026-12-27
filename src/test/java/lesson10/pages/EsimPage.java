package lesson10.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class EsimPage extends BasePage {

    private static final String PATH = "/personal/sim-to-esim-page";

    EsimPage(WebDriver driver) {
        super(driver);
    }

    public boolean isOpened() {
        return waiting().until(ExpectedConditions.urlContains(PATH));
    }
}
