package Runner;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.TestNGCucumberRunner;

@CucumberOptions(features = {"src/test/resources/Feature/MotorInsurance/MotoInsurance.feature",},
        glue ={"StepDefinition/MotorInsurance"},
        tags =("@Mv"),
        dryRun = false,
        monochrome = true)
public class TestRunner extends AbstractTestNGCucumberTests {
    private TestNGCucumberRunner testNGCucumberRunner;



}
