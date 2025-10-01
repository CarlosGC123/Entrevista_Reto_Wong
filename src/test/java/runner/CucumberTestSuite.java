package runner;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features",
        plugin = {"pretty", "json:target/cucumber/cucumber.json"},
        glue = "stepdefinition",
        tags = "@ENVIO_MENSAJES_SMS_MASIVOS",
        snippets = CucumberOptions.SnippetType.CAMELCASE
)
public class CucumberTestSuite {

}
