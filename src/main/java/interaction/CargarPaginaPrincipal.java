package interaction;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.WebDriver;
import questions.ElementoEsVisible;

import java.util.concurrent.TimeUnit;

public class CargarPaginaPrincipal implements Task {

    private final String url;
    private final Target target1;
    private final int max_intentos;
    private final long tiempo_espera;
    private final WebDriver navegador;

    public CargarPaginaPrincipal(WebDriver navegador, String url, Target target1, int maxIntentos, long tiempoEspera) {
        this.url = url;
        this.target1 = target1;
        this.max_intentos = maxIntentos;
        this.tiempo_espera = tiempoEspera;
        this.navegador = navegador;
    }

    public static CargarPaginaPrincipal EnLaUrl(WebDriver navegador, String url,Target target1, int maxIntentos, long tiempoEspera) {
        return new CargarPaginaPrincipal(navegador, url, target1, maxIntentos, tiempoEspera);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.can(BrowseTheWeb.with(navegador));
        actor.attemptsTo(Open.url(url));
        int contador = 0;
        while (contador < max_intentos) {
            try {
                if (ElementoEsVisible.EnElPage(target1,20,2).answeredBy(actor)) {
                    return;
                }
            } catch (Exception e) {
                System.out.println("Error al cargar la pagina: " + e.getMessage());
                // Se ignora y reintenta
            }
            contador++;
            try {
                TimeUnit.SECONDS.sleep(tiempo_espera);
                navegador.navigate().refresh(); // Recargar la página
                System.out.println("Recargando la pagina...");
                System.out.println("Intento: " + contador);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Error al recargar la pagina: " + e.getMessage());
                return;
            }
        }
    }
}
