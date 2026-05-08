package tests;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/** Validación de interfaz: visibilidad de componentes UI en OrangeHRM. */
public class ValidacionInterfazTest extends BaseTest {

    private static final By SIDEBAR_MENU =
            By.className("oxd-main-menu");

    private static final By TOPBAR_BREADCRUMB =
            By.className("oxd-topbar-header-breadcrumb");

    private static final By TABLE_HEADERS =
            By.xpath("//div[@role='columnheader']");

    private static final By EMPLOYEE_NAME_FIELD =
            By.xpath("//label[text()='Employee Name']"
                   + "/ancestor::div[contains(@class,'oxd-input-group')]//input");

    private static final By EMPLOYEE_ID_FIELD =
            By.xpath("//label[text()='Employee Id']"
                   + "/ancestor::div[contains(@class,'oxd-input-group')]//input");

    private static final By SEARCH_BTN =
            By.xpath("//button[@type='submit']");

    private static final By CANDIDATES_TABLE_BODY =
            By.xpath("//div[@class='oxd-table-body']");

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

    @Test(description = "TC-09: El Dashboard muestra el menú lateral y el breadcrumb")
    public void tc09_dashboardMuestraMenuLateralYBreadcrumb() {
        Assert.assertTrue(waitFor(SIDEBAR_MENU).isDisplayed(),
                "TC-09 FAIL: El menú lateral no está visible en el Dashboard.");
        Assert.assertTrue(waitFor(TOPBAR_BREADCRUMB).isDisplayed(),
                "TC-09 FAIL: El breadcrumb no está visible en el Dashboard.");
    }

    @Test(description = "TC-10: El módulo PIM muestra encabezados de tabla con al menos 4 columnas")
    public void tc10_pimMuestraEncabezadosDeTablaCorrectamente() {
        driver.get(PIM_URL);
        waitFor(TABLE_HEADERS);
        List<WebElement> encabezados = driver.findElements(TABLE_HEADERS);
        Assert.assertTrue(encabezados.size() >= 4,
                "TC-10 FAIL: Se esperaban al menos 4 columnas, encontradas: " + encabezados.size());
    }

    @Test(description = "TC-11: El formulario de búsqueda PIM tiene campos Employee Name, Employee Id y botón Search visibles")
    public void tc11_formularioBusquedaPimTieneCamposVisibles() {
        driver.get(PIM_URL);
        Assert.assertTrue(waitFor(EMPLOYEE_NAME_FIELD).isDisplayed(),
                "TC-11 FAIL: El campo 'Employee Name' no está visible.");
        Assert.assertTrue(waitFor(EMPLOYEE_ID_FIELD).isDisplayed(),
                "TC-11 FAIL: El campo 'Employee Id' no está visible.");
        Assert.assertTrue(waitFor(SEARCH_BTN).isDisplayed(),
                "TC-11 FAIL: El botón 'Search' no está visible.");
    }

    @Test(description = "TC-12: El módulo Recruitment muestra tabla de candidatos y botón Search")
    public void tc12_recruitmentMuestraTablaConEncabezados() {
        driver.get(CANDIDATES_URL);
        Assert.assertTrue(waitFor(CANDIDATES_TABLE_BODY).isDisplayed(),
                "TC-12 FAIL: El cuerpo de la tabla de candidatos no está visible.");
        Assert.assertTrue(waitFor(SEARCH_BTN).isDisplayed(),
                "TC-12 FAIL: El botón de búsqueda no está visible en Recruitment.");
    }
}
