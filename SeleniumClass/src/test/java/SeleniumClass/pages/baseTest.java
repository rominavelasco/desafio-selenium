package SeleniumClass.pages;

import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import junit.framework.Assert;

public class baseTest {
    private final String URL = "file:///C:/Users/rgvelasco/Downloads/desafio_final_selenium_java.html";
    protected WebDriver driver;

 @Before
    public final void iniciar(){
        driver = new ChromeDriver();
        driver.get(URL);
        WebElement heading = driver.findElement(By.tagName("h1"));
        String h1Text = heading.getText();
        System.out.println(h1Text);
        Assert.assertTrue(driver.findElement(By.tagName("h1")).isDisplayed());
    }

    @After
    public void cerrar() throws InterruptedException{
        Thread.sleep(3000);
        driver.quit();
    }
}
