package com.qa.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/java/com/qa/feature/GS4.feature",
        glue = {"com.qa.stepDef","com.qa.base"},
        tags = "@Assigning_the_product",
        dryRun = false,
        publish = true,
        monochrome = true,
        plugin = {
                "pretty",
                "html:target/cucumber-report/Assigning_the_product.html"
        }
)
public class Assigning_the_product_Runner extends AbstractTestNGCucumberTests {

}