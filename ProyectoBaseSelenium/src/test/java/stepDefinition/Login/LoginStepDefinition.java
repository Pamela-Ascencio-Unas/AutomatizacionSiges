package stepDefinition;

import generic.DriverFactory;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import page.LoginPage;
import org.junit.Assert;

public class LoginStepDefinition {

    LoginPage loginPage = new LoginPage();

    @Given("que el usuario abre la aplicación de Siges")
    public void abrirAplicacion() {
        // URL real de tu aplicación
        loginPage.abrirPaginaInicio("http://161.132.67.82:31098/");
    }

    @When("ingresa las credenciales válidas")
    public void ingresaCredenciales() {
        // Credenciales válidas de prueba
        loginPage.ingresarCredenciales("admin@plazafer.com", "calidad");
    }

    @Then("debe ver la pantalla de confirmación de login")
    public void verificarPantallaConfirmacion() {
        boolean visible = loginPage.esperarConfirmacionLogin(10);
        Assert.assertTrue("La confirmación de login no apareció", visible);
    }

    @And("selecciona el centro {string} y acepta")
    public void seleccionarCentroYAceptar(String centro) {
        loginPage.seleccionarCentroPorTexto(centro);
        loginPage.aceptarConfirmacion();
    }

    @And("cierro el navegador")
    public void cerrarNavegador() {
        DriverFactory.closeDriver();
    }
}
