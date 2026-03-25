package hooks;

import com.microsoft.playwright.*;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {

    private static Playwright playwright;
    private static Browser browser;
    private BrowserContext context;
    public static Page page;

    @Before
    public void setup(Scenario scenario) {
        if (playwright == null) {
            playwright = Playwright.create();
            browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                    .setHeadless(true));
        }
        context = browser.newContext();
        page = context.newPage();
    }

    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            final byte[] screenshot = page.screenshot();
            scenario.attach(screenshot, "image/png", scenario.getName());
        }
        if (page != null)
            page.close();
        if (context != null)
            context.close();
    }
}
