package SeleniumClass;

import org.junit.Test;
import org.openqa.selenium.By;

import SeleniumClass.pages.LoginPage;
import SeleniumClass.pages.baseTest;

import junit.framework.Assert;

public class testearLogin extends baseTest {
    private LoginPage loginPage;

    @Test
    public void validarLoginSucess(){
        loginPage = new LoginPage(driver);
        loginPage.realizarLogin("admin","123456");

        Assert.assertTrue(driver.findElement(By.id("login-success")).isDisplayed());
        //Validar muestra mensaje de exitoso
        String textoCompleto = driver.findElement(By.id("login-success")).getText();
        String textoBuscado = "Login realizado!"; 
        Assert.assertTrue(textoCompleto.contains(textoBuscado));

    }

    @Test
    public void validarLoginPasswordError(){
        loginPage = new LoginPage(driver);
        loginPage.realizarLogin("admin", "1234567");
        //Validar muestra mensaje de error
        Assert.assertTrue(driver.findElement(By.id("login-error")).isDisplayed());
    }


}
