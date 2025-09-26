package stepdefinition;

import interaction.CargarPaginaPrincipal;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import net.serenitybdd.core.environment.EnvironmentSpecificConfiguration;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.annotations.Managed;
import net.thucydides.core.annotations.Steps;
import net.thucydides.core.util.EnvironmentVariables;
import org.openqa.selenium.WebDriver;
import page.SMSPage;
import page.WongPage;
import questions.ElementoEsVisible;
import task.DarClick;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import task.EscribeTexto;
import java.util.concurrent.TimeUnit;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.*;

public class LoginDefinition {

    @Managed
    WebDriver navegador;

    @Steps(shared = true)

    Actor actor = Actor.named("Usuario");

    @Before
    public void configuracionInicial() {
        setTheStage(new OnlineCast());
    }

    Target target;
    private static EnvironmentVariables environmentVariables;

    @Given("usuario ingresa a la pagina de {string}")
    public void UsuarioIngresaPagina(String pagina){
        switch (pagina.toLowerCase()){
            case "wong" -> target = WongPage.CAMPO_BUSCADOR_PRODUCTO;
            case "google messages" -> target = SMSPage.BOTON_INICIAR_CHAT;
        }

        System.out.println("Environment : " + EnvironmentSpecificConfiguration.from(environmentVariables).getProperty("baseurl"));
        theActorCalled(actor.getName()).wasAbleTo(
                CargarPaginaPrincipal.EnLaUrl(
                        navegador,
                        EnvironmentSpecificConfiguration.from(environmentVariables).getProperty("baseurl"),
                        target,
                        5,
                        1
                )
        );
    }

    @Then("valido la carga correcta de la pagina")
    public void ValidoCargaCorrectaPagina() {
        theActorInTheSpotlight().should(seeThat(ElementoEsVisible.EnElPage(WongPage.BOTON_CARRITO, 5,3)));
    }

    @When("presiono el boton de mi cuenta")
    public void presionoElBotonMiCuenta() {
        theActorInTheSpotlight().attemptsTo(DarClick.enElElemento(WongPage.BOTON_MI_CUENTA));
    }

    @When("escribo mi correo {string}")
    public void escriboMiCorreo(String correo) {
        theActorInTheSpotlight().attemptsTo(EscribeTexto.enElElemento(WongPage.CAMPO_CORREO, correo));
    }

    @When("escribo mi password")
    public void EscriboPassword(){
        String password = System.getenv("PASSWORD");
        theActorInTheSpotlight().attemptsTo(EscribeTexto.enElElemento(WongPage.CAMPO_PASSWORD, password));
    }
}
