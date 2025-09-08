package hooks;

import managers.DriverManager;
import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;

public class Hooks {

    private WebDriver driver;

    @Before
    public void setUp(){

        driver= DriverManager.getDriver();
    }

    @After
    public void tearDown(){
        DriverManager.quitDriver();
    }
}

