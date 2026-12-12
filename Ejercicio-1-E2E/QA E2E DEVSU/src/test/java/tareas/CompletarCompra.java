
package tareas;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;
import java.util.concurrent.TimeUnit;
import ui.PaginaPrincipal;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class CompletarCompra implements Task {

    public static CompletarCompra ahora() {
        return Tasks.instrumented(CompletarCompra.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(

                // Esperar que aparezca la opcion para realizar el pedido
                WaitUntil.the(PaginaPrincipal.BOTON_LUGAR_ORDEN, isVisible())
                        .forNoMoreThan(10).seconds(),

                // Abrir formulario de compra
                Click.on(PaginaPrincipal.BOTON_LUGAR_ORDEN),

                // Esperar que aparezca el formulario
                WaitUntil.the(PaginaPrincipal.INPUT_NOMBRE, isVisible())
                        .forNoMoreThan(10).seconds(),

                // Completar datos del cliente
                Enter.theValue("Kevin").into(PaginaPrincipal.INPUT_NOMBRE),
                Enter.theValue("Ecuador").into(PaginaPrincipal.INPUT_PAIS),
                Enter.theValue("Quito").into(PaginaPrincipal.INPUT_CIUDAD),
                Enter.theValue("1234567890123456").into(PaginaPrincipal.INPUT_TARJETA),
                Enter.theValue("12").into(PaginaPrincipal.INPUT_MES),
                Enter.theValue("2027").into(PaginaPrincipal.INPUT_ANIO)
        );

        // Esperar 3 segundos para visualizar los datos del formulario
        try {
            TimeUnit.SECONDS.sleep(2);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Error durante la espera del formulario", e);
        }

        // Finalizar compra
        actor.attemptsTo(
                Click.on(PaginaPrincipal.BOTON_COMPRA)
        );
    }

}
