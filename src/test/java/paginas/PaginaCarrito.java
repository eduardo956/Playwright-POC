package paginas;

import com.microsoft.playwright.Page;
import java.util.List;

public class PaginaCarrito extends BasePage {

    private final String LISTA_ITEMS = "//div[@class='inventory_item_name']";
    private final String BOTON_CHECKOUT = "//button[@data-test='checkout']";

    public PaginaCarrito(Page pagina) {
        super(pagina);
    }

    public boolean productoEstaEnCarrito(String nombreProducto) {
        List<String> nombres = pagina.locator(LISTA_ITEMS).allTextContents();
        return nombres.contains(nombreProducto);
    }

    public void iniciarCheckout() {
        pagina.click(BOTON_CHECKOUT);
    }
}
