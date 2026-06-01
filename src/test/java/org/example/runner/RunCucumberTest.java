package org.example.runner;

import org.junit.platform.suite.api.*;

@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")
@ConfigurationParameter(key = "cucumber.plugin", value = "pretty, summary")
@ConfigurationParameter(key = "cucumber.glue",   value = "org.example.steps")
public class RunCucumberTest {
    // JUnit Platform Suite — no body needed
}
