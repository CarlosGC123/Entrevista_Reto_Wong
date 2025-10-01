package stepdefinition;

import interaction.EnvioMensajesMasivos;
import interaction.IniciarChat;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Hit;
import net.serenitybdd.screenplay.actions.SendKeys;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import page.SMSPage;
import page.WongPage;
import questions.ElementoEsVisible;
import task.DarClick;
import task.EscribeTexto;

import java.util.List;
import java.util.Map;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.actions.SendKeys.*;

public class SMS_Definition {

    String numero_destinatario;

    @Then("valido la carga correcta de la pagina de Google Messages")
    public void validoLaCargaCorrectaDeLaPaginaDeGoogleMessages() {
        theActorInTheSpotlight().should(seeThat(ElementoEsVisible.EnElPage(SMSPage.TEXT_MENSAJES, 5, 3)));
    }

    @When("presiono el boton Iniciar Chat")
    public void presionoElBotonIniciarChat() {
        theActorInTheSpotlight().attemptsTo(IniciarChat.EnElElemento());
    }

    @When("escribo el numero de destinatario {string}")
    public void escriboElNumeroDeDestinatario(String numero) {
        numero_destinatario = numero;
        theActorInTheSpotlight().attemptsTo(EscribeTexto.enElElemento(SMSPage.CAMPO_NUMERO, numero));
    }

    @When("selecciono el numero de contacto")
    public void seleccionoElNumeroDeContacto() {
        Target BOTON_DESTINATARIO = Target.the("Boton de destinario de numero " + numero_destinatario).located(By.xpath("//button//*[contains(text(),'" + numero_destinatario + "')]"));
        theActorInTheSpotlight().attemptsTo(DarClick.enElElemento(BOTON_DESTINATARIO));
    }

    @Then("valido la carga del contenedor del mensaje")
    public void validoLaCargaDelContenedorDelMensaje() {
        theActorInTheSpotlight().should(seeThat(ElementoEsVisible.EnElPage(SMSPage.CAMPO_CUERPO_MENSAJE, 20, 3)));
    }

    @When("escribo el mensaje de texto {string}")
    public void escriboElMensajeDeTexto(String mensaje) {
        theActorInTheSpotlight().attemptsTo(EscribeTexto.enElElemento(SMSPage.CAMPO_CUERPO_MENSAJE, mensaje));
    }

    @When("envio el mensaje")
    public void envioElMensaje() {
        theActorInTheSpotlight().attemptsTo(DarClick.enElElemento(SMSPage.BOTON_ENVIAR_SMS));
    }

    @Then("valido el envio correcto del mensaje")
    public void validoElEnvioCorrectoDelMensaje() {
        while (ElementoEsVisible.EnElPage(SMSPage.ICONO_ENVIANDO_MENSAJE, 1, 2).answeredBy(theActorInTheSpotlight())) {
            System.out.println("ENVIANDO MENSAJE, ESPERE POR FAVOR");
        }
        System.out.println("MENSAJE ENVIADO CORRECTAMENTE!!!!!");
    }

    @When("envio los mensajes de texto")
    public void envioLosMensajesDeTexto(DataTable tabla) {
        theActorInTheSpotlight().attemptsTo(EnvioMensajesMasivos.DeLaTabla(tabla));
    }
}

