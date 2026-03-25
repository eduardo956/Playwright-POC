package paginas;

import com.microsoft.playwright.Page;

public class PaginaProductos extends BasePage {

    private final String TITULO_PAGINA = "//span[@class='title']";
    private final String BOTON_CARRITO = "//a[@class='shopping_cart_link']";
    private final String BADGE_CARRITO = "//span[@class='shopping_cart_badge']";

    public PaginaProductos(Page pagina) {
        super(pagina);
    }

    public String obtenerTituloPagina() {
         return pagina.textContent(TITULO_PAGINA);
    }

    public void agregarProductoAlCarrito(String nombreProducto) {
        String formatId = nombreProducto.toLowerCase().replace(" ", "-");
        String xpathBoton = "//button[@data-test='add-to-cart-" + formatId + "']";
        pagina.click(xpathBoton);
    }

    public void irAlCarrito() {
        pagina.click(BOTON_CARRITO);
    }

    public int obtenerCantidadIconoCarrito() {
        if (pagina.isVisible(BADGE_CARRITO)) {
            String texto = pagina.textContent(BADGE_CARRITO);
            return Integer.parseInt(texto);
        }
        return 0;
    }
}
