package runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;



    @RunWith(Cucumber.class)
    @CucumberOptions(
        features = "src/test/java/features",
        glue= {"stepDefinitions","hooks"},
            monochrome = true,

        plugin={"pretty","html:target/cucmber-reports"}

                )
    public class TestRunner {
    }


