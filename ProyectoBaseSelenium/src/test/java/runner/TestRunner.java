package runner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        plugin = {"pretty", "html:target/cucumber-reports.html",
        "json:target/cucumber-reports/cotizacion-report.json",
        "junit:target/cucumber-reports/cotizacion-report.xml"},
        features = {"src/test/resources/feature"},
        glue = {"stepDefinition", "stepDefinition.login", "stepDefinition.Cotizacion"},
        monochrome = true
)
public class TestRunner {
}
