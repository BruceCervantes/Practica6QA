package tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import io.github.bonigarcia.wdm.WebDriverManager;

/**
 * Clase base de la Práctica 6.
 * @BeforeClass  inicializa el navegador una vez por clase de prueba.
 * @AfterClass   cierra el navegador al terminar todos los tests de la clase.
 * Las subclases usan @BeforeMethod / @AfterMethod para gestionar el estado por test.
 */
public class BaseTest {

    protected WebDriver driver;
    protected WebDriverWait wait;

    protected static final String LOGIN_URL =
            "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
    protected static final String DASHBOARD_URL =
            "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
    protected static final String PIM_URL =
            "https://opensource-demo.orangehrmlive.com/web/index.php/pim/viewEmployeeList";
    protected static final String ADMIN_URL =
            "https://opensource-demo.orangehrmlive.com/web/index.php/admin/viewSystemUsers";
    protected static final String CANDIDATES_URL =
            "https://opensource-demo.orangehrmlive.com/web/index.php/recruitment/viewCandidates";

    private static final By USERNAME_FIELD = By.name("username");
    private static final By PASSWORD_FIELD = By.name("password");
    private static final By LOGIN_BTN      = By.xpath("//button[@type='submit']");
    private static final By SIDEBAR_MENU   = By.className("oxd-main-menu");

    @BeforeClass
    public void initDriver() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

    protected void doLogin() {
        driver.manage().deleteAllCookies();
        driver.get(LOGIN_URL);
        waitFor(USERNAME_FIELD).sendKeys("Admin");
        driver.findElement(PASSWORD_FIELD).sendKeys("admin123");
        driver.findElement(LOGIN_BTN).click();
        waitForUrlContains("dashboard");
        waitFor(SIDEBAR_MENU); // espera a que el sidebar esté completamente renderizado
    }

    protected WebElement waitFor(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected void type(By locator, String text) {
        waitFor(locator).sendKeys(text);
    }

    protected void waitForUrlContains(String fragment) {
        wait.until(ExpectedConditions.urlContains(fragment));
    }

    protected void selectDropdownOption(By dropdown, String option) {
        click(dropdown);
        waitFor(By.xpath("//div[@role='option']//span[text()='" + option + "']")).click();
    }

    /** Espera a que el spinner AJAX de OrangeHRM desaparezca. */
    protected void waitForSpinner() {
        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(
                    By.className("oxd-loading-spinner")));
        } catch (Exception ignored) {
            // Si el spinner nunca apareció no es un error
        }
    }

    /** Navega al Dashboard y espera a que el menú lateral esté completamente renderizado. */
    protected void irAlDashboard() {
        driver.get(DASHBOARD_URL);
        waitForUrlContains("dashboard");
        waitFor(SIDEBAR_MENU);
    }
}
