package paginas;

import com.microsoft.playwright.Page;

public class PaginaCheckout extends BasePage {

    private final String CAMPO_NOMBRE = "//input[@data-test='firstName']";
    private final String CAMPO_APELLIDO = "//input[@data-test='lastName']";
    private final String CAMPO_CODIGO_POSTAL = "//input[@data-test='postalCode']";
    private final String BOTON_CONTINUAR = "//input[@data-test='continue']";
    private final String BOTON_FINALIZAR = "//button[@data-test='finish']";
    private final String MENSAJE_EXITO = "//h2[@class='complete-header']";

    public PaginaCheckout(Page pagina) {
        super(pagina);
    }

    public void completarInformacion(String nombre, String apellido, String codigoPostal) {
        pagina.fill(CAMPO_NOMBRE, nombre);
        pagina.fill(CAMPO_APELLIDO, apellido);
        pagina.fill(CAMPO_CODIGO_POSTAL, codigoPostal);
        pagina.click(BOTON_CONTINUAR);
    }

    public void finalizarCompra() {
        pagina.click(BOTON_FINALIZAR);
    }

    public String obtenerMensajeExito() {
        return pagina.textContent(MENSAJE_EXITO);
    }
}
