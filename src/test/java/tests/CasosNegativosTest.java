package tests;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/** Casos negativos: entradas inválidas en el login de OrangeHRM. */
public class CasosNegativosTest extends BaseTest {

    private static final By USERNAME_FIELD = By.name("username");
    private static final By PASSWORD_FIELD = By.name("password");
    private static final By LOGIN_BTN      = By.xpath("//button[@type='submit']");
    private static final By ALERT_ERROR    = By.className("oxd-alert-content-text");
    private static final By FIELD_ERRORS   = By.className("oxd-input-field-error-message");

    @BeforeMethod
    public void irAPaginaLogin() {
        driver.manage().deleteAllCookies();
        driver.get(LOGIN_URL);
        waitFor(USERNAME_FIELD);
    }

    @AfterMethod
    public void limpiarEstado() {
        driver.manage().deleteAllCookies();
    }

    @Test(description = "TC-05: Contraseña incorrecta muestra 'Invalid credentials'")
    public void tc05_loginContrasenaIncorrectaMuestraError() {
        driver.findElement(USERNAME_FIELD).sendKeys("Admin");
        driver.findElement(PASSWORD_FIELD).sendKeys("claveIncorrecta_123");
        driver.findElement(LOGIN_BTN).click();
        WebElement alerta = waitFor(ALERT_ERROR);
        Assert.assertTrue(alerta.isDisplayed(),
                "TC-05 FAIL: El mensaje de error no está visible.");
        Assert.assertEquals(alerta.getText(), "Invalid credentials",
                "TC-05 FAIL: Mensaje inesperado: " + alerta.getText());
    }

    @Test(description = "TC-06: Usuario inexistente muestra 'Invalid credentials'")
    public void tc06_loginUsuarioInexistenteMuestraError() {
        driver.findElement(USERNAME_FIELD).sendKeys("UsuarioFalso_XYZ_999");
        driver.findElement(PASSWORD_FIELD).sendKeys("pass12345");
        driver.findElement(LOGIN_BTN).click();
        WebElement alerta = waitFor(ALERT_ERROR);
        Assert.assertEquals(alerta.getText(), "Invalid credentials",
                "TC-06 FAIL: Mensaje inesperado: " + alerta.getText());
    }

    @Test(description = "TC-07: Campos vacíos muestran dos mensajes 'Required'")
    public void tc07_loginCamposVaciosMuestraDosMensajesRequerido() {
        driver.findElement(LOGIN_BTN).click();
        waitFor(FIELD_ERRORS);
        List<WebElement> errores = driver.findElements(FIELD_ERRORS);
        Assert.assertEquals(errores.size(), 2,
                "TC-07 FAIL: Se esperaban 2 mensajes 'Required', encontrados: " + errores.size());
        Assert.assertTrue(errores.stream().allMatch(e -> e.getText().equals("Required")),
                "TC-07 FAIL: Todos los errores deberían decir 'Required'.");
    }

    @Test(description = "TC-08: Solo username sin password muestra 'Required' en contraseña")
    public void tc08_loginSoloConUsuarioRequiereContrasena() {
        driver.findElement(USERNAME_FIELD).sendKeys("Admin");
        driver.findElement(LOGIN_BTN).click();
        waitFor(FIELD_ERRORS);
        List<WebElement> errores = driver.findElements(FIELD_ERRORS);
        Assert.assertFalse(errores.isEmpty(),
                "TC-08 FAIL: Se esperaba al menos un error de validación.");
        Assert.assertEquals(errores.get(0).getText(), "Required",
                "TC-08 FAIL: El mensaje debería ser 'Required'.");
    }
}
