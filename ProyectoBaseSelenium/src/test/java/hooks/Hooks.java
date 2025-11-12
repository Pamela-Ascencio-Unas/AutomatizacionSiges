package hooks;

import generic.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {

    @Before(order = 0)
    public void setup() {
        System.out.println("Inicializando driver...");
        DriverFactory.inicializarDriver();
    }

    @After(order = 0)
    public void tearDown() {
        System.out.println("Cerrando driver...");
        DriverFactory.closeDriver();
    }
}

