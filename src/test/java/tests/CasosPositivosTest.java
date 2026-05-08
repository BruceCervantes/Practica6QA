package tests;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/** Casos positivos: flujos exitosos sobre OrangeHRM. */
public class CasosPositivosTest extends BaseTest {

    private static final By BREADCRUMB =
            By.className("oxd-topbar-header-breadcrumb");

    private static final By EMPLOYMENT_STATUS_DROPDOWN =
            By.xpath("//label[text()='Employment Status']"
                   + "/ancestor::div[contains(@class,'oxd-input-group')]"
                   + "//div[@class='oxd-select-text-input']");

    private static final By SEARCH_BTN =
            By.xpath("//button[@type='submit']");

    // Usa '.' en lugar de 'text()' para capturar el contenido textual completo del span
    private static final By RESULTS_COUNT =
            By.xpath("//span[contains(@class,'oxd-text--span') and contains(.,'Record')]");

    private static final By ADMIN_TABLE_ROWS =
            By.xpath("//div[@class='oxd-table-body']//div[@role='row']");

    /** Login único por clase. BaseTest.initDriver() ya se ejecutó antes que este método. */
    @BeforeClass(alwaysRun = true)
    public void iniciarSesion() {
        doLogin();
    }

    /** Antes de cada test, vuelve al Dashboard para garantizar un estado de partida limpio. */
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

    @Test(description = "TC-01: Login exitoso redirige al Dashboard con breadcrumb visible")
    public void tc01_loginExitosoRedirigeDashboard() {
        Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"),
                "TC-01 FAIL: La URL no contiene 'dashboard'.");
        Assert.assertTrue(waitFor(BREADCRUMB).isDisplayed(),
                "TC-01 FAIL: El breadcrumb del Dashboard no está visible.");
    }

    @Test(description = "TC-02: Búsqueda sin filtros retorna empleados en PIM")
    public void tc02_busquedaSinFiltroRetornaEmpleados() {
        driver.get(PIM_URL);
        waitFor(SEARCH_BTN);
        click(SEARCH_BTN);
        waitForSpinner();
        String resultsText = waitFor(RESULTS_COUNT).getText();
        Assert.assertTrue(resultsText.contains("Record"),
                "TC-02 FAIL: No se encontraron registros. Texto actual: " + resultsText);
    }

    @Test(description = "TC-03: Filtro por Employment Status retorna resultados en PIM")
    public void tc03_filtroPorEstadoLaboralRetornaResultados() {
        driver.get(PIM_URL);
        waitFor(SEARCH_BTN);
        selectDropdownOption(EMPLOYMENT_STATUS_DROPDOWN, "Full-Time Permanent");
        click(SEARCH_BTN);
        waitForSpinner();
        String resultsText = waitFor(RESULTS_COUNT).getText();
        Assert.assertTrue(resultsText.contains("Record"),
                "TC-03 FAIL: El filtro no retornó resultados. Texto: " + resultsText);
    }

    @Test(description = "TC-04: Módulo Admin carga la tabla de usuarios correctamente")
    public void tc04_listaUsuariosAdminCargaCorrectamente() {
        driver.get(ADMIN_URL);
        waitForUrlContains("admin");
        waitFor(ADMIN_TABLE_ROWS);
        List<WebElement> filas = driver.findElements(ADMIN_TABLE_ROWS);
        Assert.assertFalse(filas.isEmpty(),
                "TC-04 FAIL: La tabla de usuarios Admin está vacía.");
    }
}
