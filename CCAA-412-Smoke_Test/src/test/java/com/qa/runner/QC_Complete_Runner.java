package com.qa.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/java/com/qa/feature/GS4.feature",
        glue = {"com.qa.stepDef","com.qa.base"},
        tags = "@In_QC_Completing_Progress",
        dryRun = false,
        publish = true,
        monochrome = true,
        plugin = {
                "pretty",
                "html:target/cucumber-report/In_QC_Completing_Progress.html"
        }
)
public class QC_Complete_Runner extends AbstractTestNGCucumberTests {

}