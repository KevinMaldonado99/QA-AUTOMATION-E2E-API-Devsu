package runners;

// Librerías
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;
import io.cucumber.junit.CucumberOptions;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(

        //features = "src/test/resources/features",
        //features = "src/test/resources/features/Bvalidacion_Form.feature",
        features = "src/test/resources/features/Acompra.feature",
        //features = "src/test/resources/features/carrito_Vacio.feature",
        glue = {"pasosdefinitions"},
        snippets = CucumberOptions.SnippetType.CAMELCASE,
        plugin = {
                "pretty",
                "html:target/cucumber-report.html",
                "json:target/cucumber-report.json"
        }
)
public class TestRunner {
}