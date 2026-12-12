
package tareas;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.core.Serenity;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

import ui.PaginaPrincipal;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AgregarProductosCarrito implements Task {

    private String producto1;
    private String producto2;

    public AgregarProductosCarrito(String producto1, String producto2) {
        this.producto1 = producto1;
        this.producto2 = producto2;
    }

    public static AgregarProductosCarrito conDatos(String producto1, String producto2) {
        return Tasks.instrumented(AgregarProductosCarrito.class, producto1, producto2);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        System.out.println("Agregando productos: " + producto1 + " y " + producto2);

        Serenity.recordReportData()
                .withTitle("Productos agregados al carrito")
                .andContents(
                        "Producto 1: " + producto1 + "\n" +
                                "Producto 2: " + producto2
                );

        WebDriver driver = BrowseTheWeb.as(actor).getDriver();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        // Agregar el primer producto
        actor.attemptsTo(
                WaitUntil.the(PaginaPrincipal.PRODUCTO.of(producto1), isVisible())
                        .forNoMoreThan(15).seconds(),

                Click.on(PaginaPrincipal.PRODUCTO.of(producto1))
        );

        // Esperar que cargue el detalle del primer producto
        System.out.println("Esperando que cargue el detalle del primer producto...");

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//a[normalize-space()='Add to cart']")
        ));

        actor.attemptsTo(
                Click.on(PaginaPrincipal.BOTON_AGREGAR_CARRITO)
        );

        // Esperar y aceptar alerta del primer producto
        System.out.println("Esperando alerta de confirmacion del primer producto...");

        Alert alerta1 = wait.until(ExpectedConditions.alertIsPresent());

        System.out.println("Alerta encontrada: " + alerta1.getText());

        alerta1.accept();

        System.out.println("Alerta del primer producto aceptada correctamente.");

        // Regresar a la página principal y agregar el segundo producto
        actor.attemptsTo(
                WaitUntil.the(PaginaPrincipal.BOTON_HOME, isVisible())
                        .forNoMoreThan(15).seconds(),

                Click.on(PaginaPrincipal.BOTON_HOME),

                WaitUntil.the(PaginaPrincipal.PRODUCTO.of(producto2), isVisible())
                        .forNoMoreThan(15).seconds(),

                Click.on(PaginaPrincipal.PRODUCTO.of(producto2))
        );

        // Esperar que cargue el detalle del segundo producto
        System.out.println("Esperando que cargue el detalle del segundo producto...");

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//a[normalize-space()='Add to cart']")
        ));

        actor.attemptsTo(
                Click.on(PaginaPrincipal.BOTON_AGREGAR_CARRITO)
        );

        // Esperar y aceptar alerta del segundo producto
        System.out.println("Esperando alerta de confirmacion del segundo producto...");

        Alert alerta2 = wait.until(ExpectedConditions.alertIsPresent());

        System.out.println("Alerta encontrada: " + alerta2.getText());

        alerta2.accept();

        System.out.println("Alerta del segundo producto aceptada correctamente.");

        System.out.println("Ambos productos fueron agregados al carrito.");
    }
}
