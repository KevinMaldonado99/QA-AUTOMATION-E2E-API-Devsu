
package ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaPrincipal {

    // Productos disponibles
    public static final Target PRODUCTO =
            Target.the("producto {0}")
                    .locatedBy("//a[normalize-space(text())='{0}']");

    // Boton para agregar productos al carrito
    public static final Target BOTON_AGREGAR_CARRITO =
            Target.the("boton agregar al carrito")
                    .located(By.linkText("Add to cart"));

    // Navegacion
    public static final Target BOTON_HOME =
            Target.the("boton home")
                    .located(By.id("nava"));

    public static final Target BOTON_CARRITO =
            Target.the("boton carrito")
                    .located(By.id("cartur"));

    // Formulario de compra
    public static final Target BOTON_LUGAR_ORDEN =
            Target.the("boton lugar orden")
                    .located(By.xpath("//button[normalize-space()='Place Order']"));

    public static final Target INPUT_NOMBRE =
            Target.the("campo nombre")
                    .located(By.id("name"));

    public static final Target INPUT_PAIS =
            Target.the("campo pais")
                    .located(By.id("country"));

    public static final Target INPUT_CIUDAD =
            Target.the("campo ciudad")
                    .located(By.id("city"));

    public static final Target INPUT_TARJETA =
            Target.the("campo tarjeta")
                    .located(By.id("card"));

    public static final Target INPUT_MES =
            Target.the("campo mes")
                    .located(By.id("month"));

    public static final Target INPUT_ANIO =
            Target.the("campo anio")
                    .located(By.id("year"));

    public static final Target BOTON_COMPRA =
            Target.the("boton compra")
                    .located(By.xpath("//button[normalize-space()='Purchase']"));

    // Confirmacion de compra
    public static final Target MENSAJE_COMPRA_EXITOSA =
            Target.the("mensaje de compra exitosa")
                    .located(By.xpath("//h2[contains(text(),'Thank you for your purchase')]"));

    public static final Target TEXTO_CONFIRMACION =
            Target.the("texto de confirmacion de compra")
                    .located(By.className("sweet-alert"));

    // Validar productos en carritos
    public static final Target PRODUCTO_EN_CARRITO =
            Target.the("producto {0} dentro del carrito")
                    .locatedBy("//tbody[@id='tbodyid']//td[2][normalize-space()='{0}']");

    // Cantidad de productos en el carrito
    public static final Target FILAS_CARRITO =
            Target.the("filas de productos en el carrito")
                    .located(By.xpath("//tbody[@id='tbodyid']/tr"));

    // Precio individual de cada producto
    public static final Target PRECIO_PRODUCTO_EN_CARRITO =
            Target.the("precio del producto {0}")
                    .locatedBy("//tbody[@id='tbodyid']//tr[td[normalize-space()='{0}']]/td[3]");

    // Total de la compra
    public static final Target TOTAL_CARRITO =
            Target.the("total de productos en el carrito")
                    .located(By.id("totalp"));
}
