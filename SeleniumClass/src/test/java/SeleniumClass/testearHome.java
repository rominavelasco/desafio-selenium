package SeleniumClass;

import org.junit.Test;
import org.openqa.selenium.By;

import SeleniumClass.pages.HomePage;
import SeleniumClass.pages.LoginPage;
import SeleniumClass.pages.baseTest;

import junit.framework.Assert;

public class testearHome extends baseTest{
    private LoginPage loginPage;
    private HomePage homePage;
    
    @Test
    public void validarPromocion() throws InterruptedException{
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
        
        loginPage.realizarLogin("admin", "123456");
        Thread.sleep(3000);
        Assert.assertTrue(driver.findElement(By.id("promotion-button")).isDisplayed());

        homePage.clickVerPromocion();
        String actualMessage = homePage.handleAlertAndGetText();
        Assert.assertEquals(actualMessage, "🎁 Promoção liberada: 20% OFF em banho completo!");
        Thread.sleep(3000);
        Assert.assertTrue(driver.findElement(By.id("promotion-message")).isDisplayed());
        String mensagem = driver.findElement(By.id("promotion-message")).getText();
        Assert.assertEquals("🎉 Promoção especial: banho completo com 20% OFF + brinde!",mensagem);

    }

    @Test
        public void realizarLogout() throws InterruptedException{
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
        loginPage.realizarLogin("admin", "123456");
        Thread.sleep(3000);
        Assert.assertTrue(driver.findElement(By.id("logout-button")).isDisplayed());
        homePage.clickLogout();
    }

}
