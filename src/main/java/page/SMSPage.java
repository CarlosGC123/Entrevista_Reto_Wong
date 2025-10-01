package page;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class SMSPage extends PageObject {

    public static final Target BOTON_INICIAR_CHAT = Target.the("Boton de iniciar chat").located(By.xpath("//*[@class='fab-icon-label-container ng-star-inserted']"));
    public static final Target TEXT_MENSAJES = Target.the("Texto de Mensajes").located(By.xpath("//h1//*[contains(text(),'Mensajes')]"));
    public static final Target CAMPO_NUMERO = Target.the("Campo para escribir el numero de destinatario").located(By.xpath("//*[@placeholder='Escribe un nombre, un teléfono o un correo']"));
    public static final Target CAMPO_CUERPO_MENSAJE = Target.the("Campo del cuerpo para enviar mensaje").located(By.xpath("//textarea"));
    public static final Target BOTON_ENVIAR_SMS = Target.the("Boton para enviar mensaje").located(By.xpath("//*[contains(@class,'button inline mat-unthemed ng-star-inserted')]"));
    public static final Target ICONO_ENVIANDO_MENSAJE = Target.the("Icono que indica que el mensaje se esta enviando").located(By.xpath("//mws-message-status//*[@fill-rule='evenodd']"));
    public static final Target ICONO_MENSAJE_ENVIADO = Target.the("Icono que indica que el mensaje ha sido enviado").located(By.xpath("//mws-icon[@class='mat-mdc-tooltip-trigger status-icon delivered-icon ng-star-inserted']"));
}
