package SeleniumClass.pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomePage {
public WebDriver driver;

    @FindBy(id = "promotion-button")
    public WebElement botonPromocion;

     @FindBy(id = "open-register-page")
    public WebElement botonRegister;

    @FindBy(id = "logout-button")
    public WebElement botonLogout;
    
    public HomePage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    
    public void clickVerPromocion(){
        botonPromocion.click();
    }

    public void clickRegisterPet(){
        botonRegister.click();
    }
    
    public void clickLogout(){
        botonLogout.click();
    }

    // Método clave: Espera la alerta, extrae el texto y la acepta
    public String handleAlertAndGetText() {
        //Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        Alert confirm = driver.switchTo().alert();
        String alertText = confirm.getText();
        //alert.accept(); // O usa alert.dismiss() si deseas cancelar
        confirm.dismiss();
        return alertText;
    }
}
