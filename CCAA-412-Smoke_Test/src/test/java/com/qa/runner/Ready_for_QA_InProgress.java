package com.qa.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/java/com/qa/feature/GS4.feature",
        glue = {"com.qa.stepDef","com.qa.base"},
        tags = "@InCapture_progress_Ready_for_QA",
        dryRun = false,
        publish = true,
        monochrome = true,
        plugin = {
                "pretty",
                "html:target/cucumber-report/InCapture_progress_Ready_for_QA.html"
        }
)
public class Ready_for_QA_InProgress extends AbstractTestNGCucumberTests {

}