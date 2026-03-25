package paginas;

import com.microsoft.playwright.Page;

public abstract class BasePage {
    protected final Page pagina;

    public BasePage(Page pagina) {
        this.pagina = pagina;
    }

    public void esperarCargaCompleta() {
        pagina.waitForLoadState();
    }
}
