package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    WebDriver driver;
    //locators

    private By usernamef = By.xpath("//input[@name='username']");
    private By passwordf = By.xpath("//input[@name='password']");
    private By submitb = By.xpath("//button[@id='submit']");

    public LoginPage(WebDriver driver){
        this.driver=driver;
    }

    public void enterUsername(String username){
        driver.findElement(usernamef).sendKeys(username);

    }

    public void enterPassword(String password){
        driver.findElement(passwordf).sendKeys(password);
    }

    public void clickSubmit(){
        driver.findElement(submitb).click();
    }

public void ScrollPage(){

    JavascriptExecutor js=(JavascriptExecutor) driver;
    js.executeScript("window.scrollBy(0,400)");
}












}
