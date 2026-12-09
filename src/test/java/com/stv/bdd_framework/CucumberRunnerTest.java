package com.stv.bdd_framework;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "classpath:com/stv/bdd_framework/features", glue = "com.stv.bdd_framework.steps", plugin = {
    "pretty", "html:target/cucumber-report.html" })
public class CucumberRunnerTest extends AbstractTestNGCucumberTests {
}
