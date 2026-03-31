package com.qa.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/java/com/qa/feature/GS4.feature",
        glue = {"com.qa.stepDef","com.qa.base"},
        tags = "@Login",
        dryRun = false,
        publish = true,
        monochrome = true,
        plugin = {
                "pretty",
                "html:target/cucumber-report/Login.html"
        }
)
public class Login_Runner extends AbstractTestNGCucumberTests {

}