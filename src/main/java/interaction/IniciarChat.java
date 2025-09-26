package interaction;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import page.SMSPage;
import task.DarClick;

public class IniciarChat implements Task {

    public static IniciarChat EnElElemento(){
        return new IniciarChat();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(DarClick.enElElemento(SMSPage.BOTON_INICIAR_CHAT));
    }
}
