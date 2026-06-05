package SeleniumClass;

import java.util.List;

import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import SeleniumClass.pages.HomePage;
import SeleniumClass.pages.LoginPage;
import SeleniumClass.pages.PetRegisterPage;
import SeleniumClass.pages.baseTest;

import junit.framework.Assert;

public class testearRegister extends baseTest{

    private LoginPage loginPage;
    private HomePage homePage;
    private PetRegisterPage petRegisterPage;

    @Test
    public void validarIngresoCampoObligatorio() throws InterruptedException{
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
        petRegisterPage = new PetRegisterPage(driver);
        
        loginPage.realizarLogin("admin", "123456");
        Thread.sleep(3000);
        Assert.assertTrue(driver.findElement(By.id("open-register-page")).isDisplayed());
        homePage.clickRegisterPet();
        petRegisterPage.realizarRegisterPet("Mandarina", "Angie", "Gato");

        List<WebElement> lineas = driver.findElements(By.xpath("//table[@id=\"pets-table\"]//tbody//tr"));
        Assert.assertEquals(4, lineas.size());
        System.out.println("Linea 4: " + lineas.get(3).getText());
        
        Assert.assertEquals("Mandarina Angie Gato — Não", lineas.get(3).getText());

    }

}
