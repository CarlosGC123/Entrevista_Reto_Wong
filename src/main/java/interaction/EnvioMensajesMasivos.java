package interaction;

import io.cucumber.datatable.DataTable;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Hit;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import page.SMSPage;
import questions.ElementoEsVisible;
import task.DarClick;
import task.EscribeTexto;

import javax.xml.crypto.Data;
import java.util.List;
import java.util.Map;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class EnvioMensajesMasivos implements Task {

    private final DataTable tabla;

    public EnvioMensajesMasivos(DataTable tabla) {
        this.tabla = tabla;
    }

    public static EnvioMensajesMasivos DeLaTabla(DataTable tabla){
        return new EnvioMensajesMasivos(tabla);
    }
    @Override
    public <T extends Actor> void performAs(T actor){
        // Convierte la tabla en una lista de mapas para una fácil manipulación
        List<Map<String, String>> mensajes = tabla.asMaps(String.class, String.class);
        System.out.println("Hay " + mensajes.size() + " mensajes por enviar");

        for (Map<String, String> fila : mensajes) {
            String telefono = fila.get("Telefono");
            String mensaje = fila.get("Mensaje");
            Target boton = Target.the("Boton de destinario de numero " + telefono).located(By.xpath("//button//*[contains(text(),'" + telefono + "')]"));

            actor.attemptsTo(IniciarChat.EnElElemento(),
                    EscribeTexto.enElElemento(SMSPage.CAMPO_NUMERO, telefono),
                    DarClick.enElElemento(boton));
            actor.should(seeThat(ElementoEsVisible.EnElPage(SMSPage.CAMPO_CUERPO_MENSAJE, 20, 3)));
            actor.attemptsTo(
                    EscribeTexto.enElElemento(SMSPage.CAMPO_CUERPO_MENSAJE, mensaje),
                    Hit.the(Keys.ENTER).into(SMSPage.CAMPO_CUERPO_MENSAJE)
            );
            while (ElementoEsVisible.EnElPage(SMSPage.ICONO_ENVIANDO_MENSAJE, 2, 2).answeredBy(actor))
            {
                System.out.println("ENVIANDO MENSAJE, ESPERE POR FAVOR");
                if (ElementoEsVisible.EnElPage(SMSPage.ICONO_MENSAJE_ENVIADO, 2, 1).answeredBy(actor))
                {
                    System.out.println("EL MENSAJE SE HA ENVIADO CORRECTAMENTE");
                    break;
                }
            }
            System.out.println("Enviando mensaje a: " + telefono + " con el texto: " + mensaje);
        }
    }
}


