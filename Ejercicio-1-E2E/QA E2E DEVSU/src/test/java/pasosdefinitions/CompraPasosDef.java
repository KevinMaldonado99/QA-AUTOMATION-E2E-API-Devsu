
package pasosdefinitions;

import io.cucumber.java.en.*;
import net.serenitybdd.core.Serenity;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.thucydides.core.annotations.Managed;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

import tareas.ValidarCarrito;
import tareas.AgregarProductosCarrito;
import tareas.CompletarCompra;
import ui.PaginaPrincipal;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

public class CompraPasosDef {

    @Managed(driver = "firefox")
    WebDriver navegador;

    Actor usuario = Actor.named("Kevin");

    String productoComprado1;
    String productoComprado2;
    String mensajeValidacion;

    @Given("el usuario abre la pagina de Demoblaze")
    public void abrirPaginaDemoblaze() {

        navegador.manage().window().maximize();
        navegador.get("https://www.demoblaze.com");

        usuario.can(BrowseTheWeb.with(navegador));
    }

    @When("el usuario agrega {string} y {string} al carrito")
    public void agregarProductosAlCarrito(String producto1, String producto2) {

        productoComprado1 = producto1;
        productoComprado2 = producto2;

        usuario.attemptsTo(
                AgregarProductosCarrito.conDatos(producto1, producto2)
        );
    }

    @And("el carrito contiene los dos productos")
    public void validarProductosCarrito() {

        // Abrir el carrito
        usuario.attemptsTo(
                Click.on(PaginaPrincipal.BOTON_CARRITO)
        );

        // Esperar que cargue la tabla del carrito
        usuario.attemptsTo(
                WaitUntil.the(
                        PaginaPrincipal.FILAS_CARRITO,
                        isVisible()
                ).forNoMoreThan(20).seconds()
        );

        // Esperar que aparezcan ambos productos
        usuario.attemptsTo(
                WaitUntil.the(
                        PaginaPrincipal.PRODUCTO_EN_CARRITO.of(productoComprado1),
                        isVisible()
                ).forNoMoreThan(20).seconds(),

                WaitUntil.the(
                        PaginaPrincipal.PRODUCTO_EN_CARRITO.of(productoComprado2),
                        isVisible()
                ).forNoMoreThan(20).seconds()
        );

        // Validar cantidad, nombres, precios y total
        usuario.attemptsTo(
                ValidarCarrito.conProductos(
                        productoComprado1,
                        productoComprado2
                )
        );
    }

    @And("el usuario completa la compra")
    public void completarCompra() {

        usuario.attemptsTo(
                CompletarCompra.ahora()
        );
    }

    @Then("la compra deberia ser exitosa")
    public void validarCompra() {

        usuario.attemptsTo(
                WaitUntil.the(
                        PaginaPrincipal.MENSAJE_COMPRA_EXITOSA,
                        isVisible()
                ).forNoMoreThan(10).seconds()
        );

        usuario.should(
                seeThat(
                        Text.of(PaginaPrincipal.MENSAJE_COMPRA_EXITOSA),
                        containsString("Thank you for your purchase!")
                )
        );

        String confirmacion = Text.of(PaginaPrincipal.TEXTO_CONFIRMACION)
                .answeredBy(usuario);

        // Esperar 2 segundos para visualizar el resumen de la compra
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Error durante la espera del resumen de compra", e);
        }

        System.out.println("====================================");
        System.out.println("COMPRA REALIZADA CORRECTAMENTE");
        System.out.println("====================================");

        System.out.println("Productos comprados:");
        System.out.println("- " + productoComprado1);
        System.out.println("- " + productoComprado2);

        System.out.println("");
        System.out.println("Detalle de confirmacion:");
        System.out.println(confirmacion);

        System.out.println("====================================");

        Serenity.recordReportData()
                .withTitle("Detalle de la compra")
                .andContents(
                        "Productos comprados:\n" +
                                "- " + productoComprado1 + "\n" +
                                "- " + productoComprado2 + "\n\n" +
                                "Confirmacion:\n" + confirmacion
                );
    }

    // Intentar comprar sin nombre ni tarjeta
    @And("el usuario intenta completar la compra sin nombre ni tarjeta")
    public void intentarCompraSinDatosObligatorios() {

        // Abrir formulario de compra
        usuario.attemptsTo(
                Click.on(PaginaPrincipal.BOTON_LUGAR_ORDEN),

                WaitUntil.the(
                        PaginaPrincipal.INPUT_NOMBRE,
                        isVisible()
                ).forNoMoreThan(10).seconds()
        );

        // Completar los campos que no forman parte de la validacion negativa
        usuario.attemptsTo(
                Enter.theValue("Ecuador").into(PaginaPrincipal.INPUT_PAIS),
                Enter.theValue("Quito").into(PaginaPrincipal.INPUT_CIUDAD),
                Enter.theValue("12").into(PaginaPrincipal.INPUT_MES),
                Enter.theValue("2027").into(PaginaPrincipal.INPUT_ANIO)
        );

        // Consultar los valores ingresados en el formulario
        String nombre = PaginaPrincipal.INPUT_NOMBRE
                .resolveFor(usuario).getAttribute("value");

        String pais = PaginaPrincipal.INPUT_PAIS
                .resolveFor(usuario).getAttribute("value");

        String ciudad = PaginaPrincipal.INPUT_CIUDAD
                .resolveFor(usuario).getAttribute("value");

        String tarjeta = PaginaPrincipal.INPUT_TARJETA
                .resolveFor(usuario).getAttribute("value");

        String mes = PaginaPrincipal.INPUT_MES
                .resolveFor(usuario).getAttribute("value");

        String anio = PaginaPrincipal.INPUT_ANIO
                .resolveFor(usuario).getAttribute("value");

        // Mostrar los datos del formulario en la terminal
        System.out.println("\n====================================");
        System.out.println("DATOS DEL FORMULARIO DE COMPRA");
        System.out.println("====================================");
        System.out.println("Nombre: " + (nombre.isEmpty() ? "VACIO" : nombre));
        System.out.println("Pais: " + pais);
        System.out.println("Ciudad: " + ciudad);
        System.out.println("Tarjeta de credito: " +
                (tarjeta.isEmpty() ? "VACIO" : tarjeta));
        System.out.println("Mes: " + mes);
        System.out.println("Anio: " + anio);
        System.out.println("====================================");

        // Validar los valores de los campos
        assertThat("El campo nombre debe estar vacio", nombre, is(""));
        assertThat("El campo pais no es correcto", pais, is("Ecuador"));
        assertThat("El campo ciudad no es correcto", ciudad, is("Quito"));
        assertThat("El campo tarjeta debe estar vacio", tarjeta, is(""));
        assertThat("El campo mes no es correcto", mes, is("12"));
        assertThat("El campo anio no es correcto", anio, is("2027"));

        // Esperar 3 segundos para visualizar el formulario
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Error durante la espera del formulario", e);
        }

        // Presionar Purchase
        usuario.attemptsTo(
                Click.on(PaginaPrincipal.BOTON_COMPRA)
        );

        // Esperar la alerta de Demoblaze
        WebDriverWait wait = new WebDriverWait(
                navegador, Duration.ofSeconds(10)
        );

        Alert alerta = wait.until(
                ExpectedConditions.alertIsPresent()
        );

        // Capturar el mensaje
        mensajeValidacion = alerta.getText();

        System.out.println("Mensaje mostrado: " + mensajeValidacion);

        // Aceptar la alerta
        alerta.accept();
    }

    @Then("el sistema deberia impedir la compra por campos obligatorios")
    public void validarCamposObligatorios() {

        // Validar el mensaje mostrado por Demoblaze
        assertThat(
                "El mensaje de validacion no es el esperado",
                mensajeValidacion,
                is("Please fill out Name and Creditcard.")
        );

        System.out.println("====================================");
        System.out.println("VALIDACION DE CAMPOS OBLIGATORIOS");
        System.out.println("Mensaje: " + mensajeValidacion);
        System.out.println("La compra fue impedida correctamente.");
        System.out.println("====================================");

        // Registrar evidencia en Serenity
        Serenity.recordReportData()
                .withTitle("Validacion de campos obligatorios")
                .andContents(
                        "Nombre: VACIO\n" +
                                "Pais: Ecuador\n" +
                                "Ciudad: Quito\n" +
                                "Tarjeta de credito: VACIO\n" +
                                "Mes: 12\n" +
                                "Anio: 2027\n\n" +
                                "Mensaje mostrado: " + mensajeValidacion + "\n" +
                                "Resultado: La compra fue impedida correctamente."
                );
    }

    // Intentar comprar con el carrito vacio
    @When("el usuario intenta comprar sin productos en el carrito")
    public void intentarComprarConCarritoVacio() {

        // Abrir el carrito
        usuario.attemptsTo(
                Click.on(PaginaPrincipal.BOTON_CARRITO)
        );

        // Esperar a que cargue la pagina del carrito
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Error esperando el carrito", e);
        }

        // Comprobar la cantidad de productos
        int cantidadProductos = PaginaPrincipal.FILAS_CARRITO
                .resolveAllFor(usuario).size();

        System.out.println("====================================");
        System.out.println("VALIDACION DE CARRITO VACIO");
        System.out.println("Cantidad de productos: " + cantidadProductos);

        // Verificar que el carrito no tenga productos
        assertThat(
                "El carrito debe estar vacio",
                cantidadProductos,
                is(0)
        );

        System.out.println("El carrito se encuentra vacio.");

        // Intentar abrir Place Order
        usuario.attemptsTo(
                Click.on(PaginaPrincipal.BOTON_LUGAR_ORDEN)
        );

        System.out.println("Se presiono Place Order sin productos.");
        System.out.println("====================================");
    }

    // Validar que se pueda abrir el formulario con el carrito vacio
    @Then("el sistema permite abrir el formulario de compra con el carrito vacio")
    public void validarCompraConCarritoVacio() {

        // Verificar que el formulario de compra se haya abierto
        boolean formularioVisible = PaginaPrincipal.INPUT_NOMBRE
                .resolveFor(usuario).isVisible();

        assertThat(
                "El formulario de compra deberia estar visible",
                formularioVisible,
                is(true)
        );

        System.out.println("====================================");
        System.out.println("RESULTADO DE LA PRUEBA");
        System.out.println("Carrito vacio: confirmado.");
        System.out.println("Formulario Place Order: abierto.");
        System.out.println("No se agregaron productos.");
        System.out.println("====================================");

        Serenity.recordReportData()
                .withTitle("Validacion de carrito vacio")
                .andContents(
                        "Cantidad de productos: 0\n" +
                                "Formulario Place Order: abierto\n" +
                                "No se agregaron productos al carrito."
                );
    }

}
