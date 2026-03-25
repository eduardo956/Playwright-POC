package pasos;

import com.microsoft.playwright.Page;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;
import org.junit.jupiter.api.Assertions;
import paginas.PaginaLogin;
import paginas.PaginaProductos;
import paginas.PaginaCarrito;
import paginas.PaginaCheckout;
import hooks.Hooks;

public class StepDefinitions {

    private Page getPagina() {
        return Hooks.page;
    }

    private PaginaLogin getPaginaLogin() {
        return new PaginaLogin(getPagina());
    }

    private PaginaProductos getPaginaProductos() {
        return new PaginaProductos(getPagina());
    }

    private PaginaCarrito getPaginaCarrito() {
        return new PaginaCarrito(getPagina());
    }

    private PaginaCheckout getPaginaCheckout() {
        return new PaginaCheckout(getPagina());
    }

    @Given("que el usuario navega a la página de Sauce Demo")
    public void que_el_usuario_navega_a_la_pagina_de_sauce_demo() {
        getPaginaLogin().navegarPagina();
    }

    @When("el usuario ingresa sus credenciales {string} y {string}")
    public void el_usuario_ingresa_sus_credenciales(String usuario, String contrasenia) {
        getPaginaLogin().iniciarSesion(usuario, contrasenia);
    }

    @Then("el usuario accede exitosamente a la página de productos {string}")
    public void el_usuario_accede_exitosamente_a_la_pagina_de_productos(String tituloEsperado) {
        String tituloActual = getPaginaProductos().obtenerTituloPagina();
        Assertions.assertTrue(tituloActual.equalsIgnoreCase(tituloEsperado));
    }

    @Then("el sistema muestra un mensaje de error que indica que el usuario está bloqueado")
    public void el_sistema_muestra_un_mensaje_de_error_de_bloqueo() {
        String mensaje = getPaginaLogin().obtenerMensajeError();
        Assertions.assertTrue(mensaje.contains("locked out"));
    }

    @Then("el sistema indica que el usuario o contraseña no son correctos")
    public void el_sistema_indica_credenciales_invalidas() {
        String mensaje = getPaginaLogin().obtenerMensajeError();
        Assertions.assertTrue(mensaje.contains("Username and password do not match"));
    }

    @Given("que el usuario ha iniciado sesión con {string} y {string}")
    public void inicio_sesion_previo(String usuario, String contrasenia) {
        getPaginaLogin().navegarPagina();
        getPaginaLogin().iniciarSesion(usuario, contrasenia);
    }

    @When("el usuario agrega el producto {string} al carrito")
    public void agrego_producto(String producto) {
        getPaginaProductos().agregarProductoAlCarrito(producto);
    }

    @And("el usuario visualiza el carrito de compras")
    public void visualizo_carrito() {
        getPaginaProductos().irAlCarrito();
    }

    @Then("el producto {string} debe estar presente en el carrito")
    public void verifico_producto_en_carrito(String producto) {
        Assertions.assertTrue(getPaginaCarrito().productoEstaEnCarrito(producto));
    }

    @And("el usuario completa el proceso de compra con los datos {string}, {string}, {string}")
    public void completo_proceso_compra(String nombre, String apellido, String cp) {
        getPaginaCarrito().iniciarCheckout();
        getPaginaCheckout().completarInformacion(nombre, apellido, cp);
        getPaginaCheckout().finalizarCompra();
    }

    @Then("el sistema confirma la compra con el mensaje {string}")
    public void confirmo_compra(String mensajeEsperado) {
        String mensajeActual = getPaginaCheckout().obtenerMensajeExito();
        Assertions.assertEquals(mensajeEsperado, mensajeActual);
    }
}
