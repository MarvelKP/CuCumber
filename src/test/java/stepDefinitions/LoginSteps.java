package stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import managers.DriverManager;
import org.openqa.selenium.WebDriver;
import pages.LoginPage;
import utilities.FileReaderManager;

public class LoginSteps {

    WebDriver driver = DriverManager.getDriver();
    LoginPage loginPage = new LoginPage(driver);

    @Given("I am on the login page")
    public void i_am_on_the_login_page(){
        driver.get(FileReaderManager.getProperty("url"));
        throw new io.cucumber.java.PendingException();

    }

    @When("I enter valid username and password")
    public void i_enter_valid_username_and_password() throws InterruptedException {
        Thread.sleep(1000);
        loginPage.ScrollPage();
        loginPage.enterUsername(FileReaderManager.getProperty("username"));
        loginPage.enterPassword(FileReaderManager.getProperty("password"));
        throw new io.cucumber.java.PendingException();
    }

    @And("I click oon the login button")
    public void user_clicks_on_submit(){
        loginPage.clickSubmit();
        throw new io.cucumber.java.PendingException();
    }
    @Then("I should be logged in successfully")
    public void user_is_on_homepage(){

        String expectedURL = "https://practicetestautomation.com/logged-in-successfully/";
        assert driver.getCurrentUrl().contains(expectedURL);
        throw new io.cucumber.java.PendingException();
    }
}
