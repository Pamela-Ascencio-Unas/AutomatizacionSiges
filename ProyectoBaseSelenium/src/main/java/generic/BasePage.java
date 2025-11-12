package generic;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage extends DriverFactory {

    protected WebDriver driver = getDriver();

    public BasePage() {
        PageFactory.initElements(driver, this);
    }

    public void waitElementVisible(WebElement element, int seconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    public boolean waitElementVisible1(WebElement element, int tiempo) {
        boolean value = false;
        System.out.println("Se prueba la espera del elemento ");
        for (int i = 0; i <= tiempo; i++) {
            try {
                Thread.sleep(500);
                value = element.isDisplayed();
                System.out.println("element de pruebaaa: "+ value);
            } catch (Exception e) {
                System.out.println("No se encontro el elemento ");
            }
        }
        return value;
    }

    public String obtenerTitulo() {
        return driver.getTitle();
    }

    public void escribirElement(WebElement elemento, String texto) {
        waitElementVisible(elemento, 30);
        elemento.clear();
        elemento.sendKeys(texto);
    }

    public void clickElement(WebElement elemento) {
        waitElementVisible(elemento, 30);
        elemento.click();
    }

    public void abrirPagina(String url) {
        driver.get(url);
    }
}
