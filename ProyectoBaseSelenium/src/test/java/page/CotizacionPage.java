package page;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

public class CotizacionPage {
    private WebDriver driver;
    private WebDriverWait wait;

    public CotizacionPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(40));
    }

    // 🔹 Acceder al módulo de Cotización
    public void irAModuloCotizacion() {
        esperarOverlay();
        WebElement cotizacion = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[normalize-space()='Cotización']")
        ));
        scrollIntoView(cotizacion);
        clickSeguro(cotizacion);
        System.out.println("✅ Accedió al módulo Cotización.");
    }

    // 🔹 Nueva Cotización
    public void nuevaCotizacion() {
        esperarOverlay();
        WebElement btnNueva = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(.,'NUEVA COTIZACIÓN')]")
        ));
        scrollIntoView(btnNueva);
        clickSeguro(btnNueva);
        System.out.println("✅ Botón 'Nueva Cotización' presionado.");
    }

    // 🔹 Seleccionar cliente
    public void seleccionarCliente(String cliente) {
        WebElement inputCliente = wait.until(ExpectedConditions.elementToBeClickable(
                By.id("DocumentoIdentidad")
        ));
        inputCliente.clear();
        inputCliente.sendKeys(cliente);
        System.out.println("✅ Cliente ingresado: " + cliente);
    }

    // 🔹 Seleccionar producto por concepto y cantidad
    public void seleccionarProductoPorConcepto(String concepto, int cantidad) {
        esperarOverlay();

        // 1. Abrir el campo Concepto
        WebElement conceptoToggle = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("span.ui-select-toggle")
        ));
        clickSeguro(conceptoToggle);

        // 2. Escribir las primeras palabras del producto
        WebElement conceptoInput = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("div.ui-select-container input")
        ));
        conceptoInput.sendKeys(concepto);
        conceptoInput.sendKeys(Keys.ENTER); // selecciona la primera coincidencia

        // 3. Ingresar cantidad
        WebElement cantidadInput = wait.until(ExpectedConditions.elementToBeClickable(
                By.id("cantidad-0")
        ));
        cantidadInput.clear();
        cantidadInput.sendKeys(String.valueOf(cantidad));

        System.out.println("✅ Producto agregado: " + concepto + " con cantidad: " + cantidad);
    }

    // 🔹 Ingresar fecha de vencimiento
    public void ingresarFechaVencimiento(String fecha) {
        WebElement fechaInput = wait.until(ExpectedConditions.elementToBeClickable(
                By.id("fechaVencimiento")
        ));
        fechaInput.clear();
        fechaInput.sendKeys(fecha);
        System.out.println("✅ Fecha de vencimiento ingresada: " + fecha);
    }

    // 🔹 Guardar cotización
    public void guardarCotizacion() {
        esperarOverlay();
        WebElement btnGuardar = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(.,'GUARDAR')]")
        ));
        clickSeguro(btnGuardar);
        System.out.println("✅ Botón 'Guardar' presionado.");
    }

    public boolean botonGuardarHabilitado() {
        WebElement btnGuardar = driver.findElement(By.xpath("//button[contains(.,'GUARDAR')]"));
        return btnGuardar.isEnabled();
    }

    // 🔹 Cerrar cotización
    public void cerrarCotizacion() {
        esperarOverlay();
        WebElement btnCerrar = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(.,'CERRAR')]")
        ));
        clickSeguro(btnCerrar);
        wait.until(ExpectedConditions.invisibilityOf(btnCerrar));
        System.out.println("✅ Botón 'Cerrar' presionado.");
    }

    // 🔹 Obtener mensajes de error (varios)
    public List<String> obtenerMensajesError() {
        List<WebElement> mensajes = driver.findElements(
                By.xpath("//td[contains(@style,'color:#bb1f1f')]")
        );
        List<String> textos = mensajes.stream()
                .map(e -> e.getText().trim())
                .filter(t -> !t.isEmpty())
                .collect(Collectors.toList());
        System.out.println("📩 Mensajes obtenidos: " + textos);
        return textos;
    }

    // 🔹 Verificar si existe cotización en bandeja por estado
    public boolean existeCotizacion(String estado) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//td[contains(text(),'" + estado + "')]")
            ));
            System.out.println("✅ Cotización encontrada con estado: " + estado);
            return true;
        } catch (Exception e) {
            System.out.println("❌ No se encontró cotización con estado: " + estado);
            return false;
        }
    }

    // 🔹 Validar que hay cotizaciones en bandeja
    public boolean hayCotizaciones() {
        return driver.findElements(By.cssSelector("tbody tr")).size() > 0;
    }

    // 🔹 Buscar cotización por cliente
    public void buscarPorCliente(String cliente) {
        WebElement filtro = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#tabla-cotizaciones_filter input")
        ));
        filtro.clear();
        filtro.sendKeys(cliente);
        filtro.sendKeys(Keys.ENTER);
        System.out.println("✅ Búsqueda realizada por cliente: " + cliente);
    }

    // 🔹 Filtrar por fechas
    public void filtrarPorFechas(String inicio, String fin) {
        WebElement fechaInicio = driver.findElement(By.cssSelector("input.datepicker-start"));
        WebElement fechaFin = driver.findElement(By.cssSelector("input.datepicker-end"));
        fechaInicio.clear();
        fechaInicio.sendKeys(inicio);
        fechaFin.clear();
        fechaFin.sendKeys(fin);
        driver.findElement(By.xpath("//button[@title='CONSULTAR']")).click();
        System.out.println("✅ Filtro aplicado: " + inicio + " - " + fin);
    }

    // ==============================
    // 🔧 MÉTODOS AUXILIARES
    // ==============================
    private void esperarOverlay() {
        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(
                    By.cssSelector(".block-ui-overlay, .loading-overlay, .modal-backdrop")
            ));
        } catch (Exception ignored) {}
    }

    private void clickSeguro(WebElement elemento) {
        try {
            elemento.click();
        } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", elemento);
        }
    }

    private void scrollIntoView(WebElement elemento) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", elemento);
    }
}
