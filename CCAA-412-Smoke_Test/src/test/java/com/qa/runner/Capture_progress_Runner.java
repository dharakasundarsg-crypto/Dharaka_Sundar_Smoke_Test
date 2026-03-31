package com.qa.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/java/com/qa/feature/GS4.feature",
        glue = {"com.qa.stepDef","com.qa.base"},
        tags = "@InCapture_progress",
        dryRun = false,
        publish = true,
        monochrome = true,
        plugin = {
                "pretty",
                "html:target/cucumber-report/InCapture_progress.html"
        }
)
public class Capture_progress_Runner extends AbstractTestNGCucumberTests {

}