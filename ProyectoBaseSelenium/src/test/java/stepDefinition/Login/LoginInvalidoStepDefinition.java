package stepDefinition.login;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import page.LoginPage;
import generic.DriverFactory;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

public class LoginInvalidoStepDefinition {

    LoginPage loginPage = new LoginPage();

    @When("ingresa el correo {string} y la contraseña {string}")
    public void ingresarCredencialesInvalidas(String email, String password) {
        loginPage.ingresarCredenciales(email, password);
    }

    @And("hace clic en el botón Iniciar")
    public void clicEnIniciar() {
        loginPage.clicIniciar();
    }

    @Then("debe mostrarse el mensaje de error {string}")
    public void validarMensajeError(String mensajeEsperado) {
        WebDriver driver = DriverFactory.getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        String mensajesReales = "";

        // 🔁 Intentar varias veces para evitar stale element
        for (int i = 0; i < 3; i++) {
            try {
                // Espera hasta que los mensajes aparezcan y estén visibles
                wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
                        By.cssSelector(".field-validation-error.text-danger")));

                // Obtiene todos los textos visibles
                List<WebElement> mensajes = driver.findElements(
                        By.cssSelector(".field-validation-error.text-danger"));

                mensajesReales = mensajes.stream()
                        .map(e -> {
                            try {
                                return e.getText().trim();
                            } catch (StaleElementReferenceException ex) {
                                return "";
                            }
                        })
                        .filter(text -> !text.isEmpty())
                        .collect(Collectors.joining(" "));

                // Si se obtuvieron mensajes válidos, salimos del bucle
                if (!mensajesReales.isEmpty()) break;

            } catch (StaleElementReferenceException e) {
                System.out.println("⚠️ Reintentando debido a StaleElementReferenceException (intento " + (i + 1) + ")");
            } catch (TimeoutException e) {
                System.out.println("⏱️ Tiempo de espera agotado esperando mensajes de error.");
            }
        }

        System.out.println("Esperado: " + mensajeEsperado);
        System.out.println("Real: " + mensajesReales);

        Assert.assertTrue(
                "No se encontró el mensaje esperado.\nEsperado: " + mensajeEsperado + "\nReal: " + mensajesReales,
                mensajesReales.contains(mensajeEsperado)
        );
    }
}
