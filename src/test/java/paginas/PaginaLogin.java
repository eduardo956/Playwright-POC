package paginas;

import com.microsoft.playwright.Page;

public class PaginaLogin extends BasePage {

    private final String CAMPO_USUARIO = "//input[@data-test='username']";
    private final String CAMPO_CONTRASENIA = "//input[@data-test='password']";
    private final String BOTON_LOGIN = "//input[@data-test='login-button']";
    private final String MENSAJE_ERROR = "//h3[@data-test='error']";

    public PaginaLogin(Page pagina) {
        super(pagina);
    }

    public void navegarPagina() {
        pagina.navigate("https://www.saucedemo.com/");
    }

    public void iniciarSesion(String usuario, String contrasenia) {
        pagina.fill(CAMPO_USUARIO, usuario);
        pagina.fill(CAMPO_CONTRASENIA, contrasenia);
        pagina.click(BOTON_LOGIN);
    }

    public boolean verificarMensajeErrorVisible() {
        return pagina.isVisible(MENSAJE_ERROR);
    }

    public String obtenerMensajeError() {
        return pagina.textContent(MENSAJE_ERROR);
    }
}
