package page;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class WongPage extends PageObject {
    
    public static final Target CAMPO_BUSCADOR_PRODUCTO = Target.the("Campo para buscar producto").located(By.xpath("//input[@placeholder='¿Que buscas hoy?']"));
    public static final Target BOTON_CARRITO = Target.the("Boton para ver carrito").located(By.xpath("//button//img"));
    public static final Target BOTON_DESPLEGAR_CATEGORIAS = Target.the("Boton para desplegar categorias").located(By.xpath("//div[@role='presentation' and @class='pa4 pointer vtex-store-drawer-0-x-openIconContainer vtex-store-drawer-0-x-openIconContainer--mobileDrawerGral']"));
    public static final Target BOTON_MI_CUENTA = Target.the("Boton de Mi Cuenta").located(By.xpath("//div[@role='button']//img[@class='vtex-store-components-3-x-imageElement vtex-store-components-3-x-imageElement--image-icon-account vtex-render-runtime-8-x-lazyload lazyloaded']"));
    public static final Target CAMPO_CORREO = Target.the("Campo para escribir correo").located(By.xpath("//input[@placeholder='Ej.: ejemplo@mail.com']"));
    public static final Target CAMPO_PASSWORD = Target.the("Campo para ingresar el password").located(By.xpath("//input[@type='password']"));
}
