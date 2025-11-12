package stepDefinition.cotizacion;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import page.CotizacionPage;
import generic.DriverFactory;

import java.util.List;

public class CotizacionStepDefinition {

    CotizacionPage cotizacionPage = new CotizacionPage(DriverFactory.getDriver());

    // Background
    @Given("que el usuario inicia sesion correctamente en SIGES")
    public void usuarioIniciaSesion() {
        // Aquí deberías reutilizar LoginStepDefinition o LoginPage
        // Por simplicidad, asumimos que ya estás logueada antes de llegar al módulo
        System.out.println("✅ Usuario ya autenticado en SIGES.");
    }

    @Given("selecciona el centro {string}")
    public void seleccionarCentro(String centro) {
        // Si tu flujo requiere seleccionar centro, implementa en LoginPage
        System.out.println("✅ Centro seleccionado: " + centro);
    }

    @Given("accede al modulo de Cotizacion")
    public void accederModuloCotizacion() {
        cotizacionPage.irAModuloCotizacion();
    }

    // Escenarios
    @When("el usuario hace clic en {string}")
    public void usuarioHaceClic(String boton) {
        if (boton.equalsIgnoreCase("Nueva Cotización")) {
            cotizacionPage.nuevaCotizacion();
        } else if (boton.equalsIgnoreCase("Guardar")) {
            cotizacionPage.guardarCotizacion();
        } else if (boton.equalsIgnoreCase("Cerrar")) {
            cotizacionPage.cerrarCotizacion();
        }
    }

    @When("deja el carrito vacio")
    public void carritoVacio() {
        // Validación simple: no hay productos en tabla
        Assert.assertFalse("El carrito no está vacío", cotizacionPage.hayCotizaciones());
    }

    @Then("el sistema muestra mensaje de error {string}")
    public void validarMensajeError(String mensajeEsperado) {
        List<String> mensajes = cotizacionPage.obtenerMensajesError();
        Assert.assertTrue("Esperado: " + mensajeEsperado + " | Reales: " + mensajes,
                mensajes.stream().anyMatch(m -> m.contains(mensajeEsperado)));
    }

    @When("selecciona un producto valido como {string}")
    public void seleccionarProductoValido(String producto) {
        cotizacionPage.seleccionarProductoPorConcepto(producto, 1);
    }

    @When("deja la fecha de vencimiento vacia")
    public void fechaVencimientoVacia() {
        cotizacionPage.ingresarFechaVencimiento("");
    }

    @When("no selecciona cliente")
    public void noSeleccionaCliente() {
        cotizacionPage.seleccionarCliente("");
    }

    @When("llena la fecha de vencimiento {string}")
    public void llenarFechaVencimiento(String fecha) {
        cotizacionPage.ingresarFechaVencimiento(fecha);
    }

    @When("selecciona cliente {string}")
    public void seleccionarCliente(String cliente) {
        cotizacionPage.seleccionarCliente(cliente);
    }

    @When("selecciona producto {string} con cantidad {int}")
    public void seleccionarProductoConCantidad(String producto, Integer cantidad) {
        cotizacionPage.seleccionarProductoPorConcepto(producto, cantidad);
    }

    @Then("la cotizacion se muestra en la lista con estado {string}")
    public void validarCotizacionEnLista(String estado) {
        Assert.assertTrue("No se encontró cotización con estado " + estado,
                cotizacionPage.existeCotizacion(estado));
    }

    @When("el usuario ingresa el nombre del cliente en el campo {string}")
    public void buscarPorCliente(String cliente) {
        cotizacionPage.buscarPorCliente(cliente);
    }

    @When("el usuario selecciona rango del {string} al {string}")
    public void filtrarPorFechas(String inicio, String fin) {
        cotizacionPage.filtrarPorFechas(inicio, fin);
    }

    @Then("las cotizaciones siguen visibles")
    public void validarPersistencia() {
        Assert.assertTrue("No hay cotizaciones visibles tras refrescar", cotizacionPage.hayCotizaciones());
    }
}
