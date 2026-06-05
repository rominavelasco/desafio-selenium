package SeleniumClass.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class PetRegisterPage {

public WebDriver driver;

    @FindBy(id = "pet-name")
    public WebElement campoPetName;

    @FindBy(id = "pet-owner")
    public WebElement campoOwner;

    @FindBy(id = "pet-species")
    private WebElement petSpeciesDropdown;
    
    @FindBy(id = "save-pet-button")
    public WebElement botonGuardarPet;


    public PetRegisterPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void validarSelect() throws InterruptedException{
        WebElement selectLinguagem = driver.findElement(By.id("language-select"));
        Select selectOpcao = new Select(selectLinguagem);
        selectOpcao.selectByValue("csharp");
    }

    //public void selectCountryByValue(String value) {
    //    Select select = new Select(countryDropdown);
    //    select.selectByValue(value);
    //}

    public void realizarRegisterPet(String pet, String owner, String specie){
        campoPetName.sendKeys(pet);
        campoOwner.sendKeys(owner);
        Select select = new Select(petSpeciesDropdown);
        select.selectByValue(specie);
        
        botonGuardarPet.click();
    }


}
