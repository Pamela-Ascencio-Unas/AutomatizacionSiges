package page;

import generic.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class LoginPage extends BasePage {

    @FindBy(id = "Email")
    private WebElement txtEmail;

    @FindBy(id = "Password")
    private WebElement txtPassword;

    @FindBy(xpath = "//button[@type='submit' and contains(@class,'btn')]")
    private WebElement btnLogin;

    @FindBy(xpath = "//div[contains(@class,'login-confirm')]")
    private WebElement loginConfirm;

    @FindBy(id = "IdCentroDeAtencionInicioSesion")
    private WebElement selectCentro;

    @FindBy(xpath = "//button[contains(@class,'btn-iniciar') and normalize-space(text())='Aceptar']")
    private WebElement btnAceptar;

    // Mensajes de error
    @FindBy(xpath = "//span[@data-valmsg-for='Email']")
    private WebElement msgErrorEmail;

    @FindBy(xpath = "//span[@data-valmsg-for='Password']")
    private WebElement msgErrorPassword;

    // ===========================
    // MÉTODOS PRINCIPALES
    // ===========================

    public void abrirPaginaInicio(String url) {
        abrirPagina(url);
    }

    public void ingresarCredenciales(String email, String password) {
        waitElementVisible(txtEmail, 10);
        txtEmail.clear();
        txtEmail.sendKeys(email);

        waitElementVisible(txtPassword, 5);
        txtPassword.clear();
        txtPassword.sendKeys(password);

        // Usamos un clic dinámico en lugar de WebElement directo para evitar errores stale
        By locatorBtn = By.xpath("//button[@type='submit' and contains(@class,'btn')]");
        WebElement btn = waitElementClickable(locatorBtn, 5);
        btn.click();
    }

    public void clicIniciar() {
        By locator = By.xpath("//button[@type='submit' and contains(@class,'btn')]");
        try {
            WebElement btn = waitElementClickable(locator, 10);
            btn.click();
        } catch (org.openqa.selenium.StaleElementReferenceException e) {
            // Si el elemento se volvió "stale", se vuelve a buscar una vez más
            WebElement btn = waitElementClickable(locator, 10);
            btn.click();
        }
    }

    public boolean esperarConfirmacionLogin(int timeoutSegundos) {
        try {
            waitElementVisible(loginConfirm, timeoutSegundos);
            return loginConfirm.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void seleccionarCentroPorTexto(String textoVisible) {
        waitElementVisible(selectCentro, 5);
        Select s = new Select(selectCentro);
        s.selectByVisibleText(textoVisible);
    }

    public void aceptarConfirmacion() {
        waitElementVisible(btnAceptar, 5);
        btnAceptar.click();
    }

    public String obtenerMensajesError() {
        StringBuilder sb = new StringBuilder();
        try {
            if (msgErrorEmail.isDisplayed()) {
                String t = msgErrorEmail.getText();
                if (t != null && !t.isBlank()) sb.append(t).append(" ");
            }
        } catch (Exception ignored) {}
        try {
            if (msgErrorPassword.isDisplayed()) {
                String t = msgErrorPassword.getText();
                if (t != null && !t.isBlank()) sb.append(t);
            }
        } catch (Exception ignored) {}
        return sb.toString().trim();
    }

    private boolean isElementPresent(WebElement element, int timeoutSeconds) {
        try {
            waitElementVisible(element, timeoutSeconds);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // Nuevo método reutilizable
    public WebElement waitElementClickable(By locator, int timeoutSeconds) {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(timeoutSeconds));
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }
}
