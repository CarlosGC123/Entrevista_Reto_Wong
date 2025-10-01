package task;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.targets.Target;
import questions.ElementoEsClickable;
import questions.ElementoEsVisible;

import java.util.concurrent.TimeUnit;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;

/*
    Clase que implementa metodos para dar click en un target
    tiene incorporado reintentos para garantizar el click
*/

public class DarClick implements Task {

    private final Target target;

    // Constructor de la clase
    public DarClick(Target target) {
        this.target = target;
    }

    //Metodo para instanciar la clase
    public static DarClick enElElemento(Target target) {
        return new DarClick(target);
    }

    // Metodo para realizar la acción de dar clic en un elemento
    @Override
    public <T extends Actor> void performAs(T actor){
        try {
            actor.should(seeThat(ElementoEsVisible.EnElPage(target,20,3)));
            TimeUnit.SECONDS.sleep(3);
            actor.should(seeThat(ElementoEsClickable.EnElPage(target,20,3)));
            System.out.println("Se hace click en el elemento : " + target.getName());
            actor.attemptsTo(Click.on(target));
        }
        catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}