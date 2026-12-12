
package tareas;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.core.Serenity;

import ui.PaginaPrincipal;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.equalTo;

public class ValidarCarrito implements Task {

    private String producto1;
    private String producto2;

    public ValidarCarrito(String producto1, String producto2) {
        this.producto1 = producto1;
        this.producto2 = producto2;
    }

    public static ValidarCarrito conProductos(String producto1, String producto2) {
        return Tasks.instrumented(
                ValidarCarrito.class, producto1, producto2
        );
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        // Validar cantidad de productos
        int cantidadProductos =
                PaginaPrincipal.FILAS_CARRITO.resolveAllFor(actor).size();

        assertThat("El carrito debe contener dos productos",
                cantidadProductos, is(2));

        // Validar nombres
        String nombre1 = PaginaPrincipal.PRODUCTO_EN_CARRITO
                .of(producto1).resolveFor(actor).getText();

        String nombre2 = PaginaPrincipal.PRODUCTO_EN_CARRITO
                .of(producto2).resolveFor(actor).getText();

        assertThat(nombre1, equalTo(producto1));
        assertThat(nombre2, equalTo(producto2));

        // Obtener precios individuales
        String precio1 = PaginaPrincipal.PRECIO_PRODUCTO_EN_CARRITO
                .of(producto1).resolveFor(actor).getText();

        String precio2 = PaginaPrincipal.PRECIO_PRODUCTO_EN_CARRITO
                .of(producto2).resolveFor(actor).getText();

        double valor1 = Double.parseDouble(
                precio1.replaceAll("[^0-9.]", "")
        );

        double valor2 = Double.parseDouble(
                precio2.replaceAll("[^0-9.]", "")
        );

        // Obtener total del carrito
        String totalTexto = PaginaPrincipal.TOTAL_CARRITO
                .resolveFor(actor).getText();

        double total = Double.parseDouble(
                totalTexto.replaceAll("[^0-9.]", "")
        );

        // Calcular y validar total
        double sumaProductos = valor1 + valor2;

        assertThat("El total del carrito no coincide",
                total, is(sumaProductos));

        // Registrar resultados en Serenity
        Serenity.recordReportData()
                .withTitle("Validacion del carrito")
                .andContents(
                        "Cantidad de productos: " + cantidadProductos + "\n\n" +
                                "Producto 1: " + nombre1 + "\n" +
                                "Precio 1: " + precio1 + "\n\n" +
                                "Producto 2: " + nombre2 + "\n" +
                                "Precio 2: " + precio2 + "\n\n" +
                                "Total esperado: " + sumaProductos + "\n" +
                                "Total mostrado: " + total
                );

        System.out.println("VALIDACION DEL CARRITO EXITOSA");
        System.out.println("Producto 1: " + nombre1 + " - " + precio1);
        System.out.println("Producto 2: " + nombre2 + " - " + precio2);
        System.out.println("Total: " + total);
    }
}
