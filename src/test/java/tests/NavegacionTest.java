package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/** Casos de navegación: desplazamiento entre módulos del sistema. */
public class NavegacionTest extends BaseTest {

    // Localizadores anclados al menú lateral para evitar coincidencias con el header
    private static final By NAV_ADMIN =
            By.xpath("//a[contains(@class,'oxd-main-menu-item')]//span[text()='Admin']");

    private static final By NAV_PIM =
            By.xpath("//a[contains(@class,'oxd-main-menu-item')]//span[text()='PIM']");

    private static final By NAV_RECRUITMENT =
            By.xpath("//a[contains(@class,'oxd-main-menu-item')]//span[text()='Recruitment']");

    private static final By NAV_LEAVE =
            By.xpath("//a[contains(@class,'oxd-main-menu-item')]//span[text()='Leave']");

    /** Login único por clase. BaseTest.initDriver() ya se ejecutó antes que este método. */
    @BeforeClass(alwaysRun = true)
    public void iniciarSesion() {
        doLogin();
    }

    /** Antes de cada test, regresa al Dashboard para garantizar un estado de partida limpio. */
    @BeforeMethod
    public void volverAlDashboardAntesDeCadaTest() {
        irAlDashboard();
    }

    /** Después de cada test, regresa al Dashboard aunque el test haya fallado. */
    @AfterMethod
    public void volverAlDashboard() {
        try {
            irAlDashboard();
        } catch (Exception ignored) { }
    }

    @Test(description = "TC-13: Clic en 'Admin' redirige al módulo de administración")
    public void tc13_navegarModuloAdmin() {
        click(NAV_ADMIN);
        waitForUrlContains("admin");
        Assert.assertTrue(driver.getCurrentUrl().contains("admin"),
                "TC-13 FAIL: La URL no contiene 'admin'. URL actual: " + driver.getCurrentUrl());
    }

    @Test(description = "TC-14: Clic en 'PIM' redirige al módulo de información de personal")
    public void tc14_navegarModuloPim() {
        click(NAV_PIM);
        waitForUrlContains("pim");
        Assert.assertTrue(driver.getCurrentUrl().contains("pim"),
                "TC-14 FAIL: La URL no contiene 'pim'. URL actual: " + driver.getCurrentUrl());
    }

    @Test(description = "TC-15: Clic en 'Recruitment' redirige al módulo de reclutamiento")
    public void tc15_navegarModuloRecruitment() {
        click(NAV_RECRUITMENT);
        waitForUrlContains("recruitment");
        Assert.assertTrue(driver.getCurrentUrl().contains("recruitment"),
                "TC-15 FAIL: La URL no contiene 'recruitment'. URL actual: " + driver.getCurrentUrl());
    }

    @Test(description = "TC-16: Clic en 'Leave' redirige al módulo de gestión de ausencias")
    public void tc16_navegarModuloLeave() {
        click(NAV_LEAVE);
        waitForUrlContains("leave");
        Assert.assertTrue(driver.getCurrentUrl().contains("leave"),
                "TC-16 FAIL: La URL no contiene 'leave'. URL actual: " + driver.getCurrentUrl());
    }
}
