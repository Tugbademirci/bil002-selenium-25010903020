package tr.edu.sakarya.bil002.web.runner;

import org.junit.platform.suite.api.Suite;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.ConfigurationParameter;

@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")
@ConfigurationParameter(key = "cucumber.glue", value = "tr.edu.sakarya.bil002.web")
@ConfigurationParameter(key = "cucumber.plugin", value = "pretty,html:target/cucumber-report.html,json:target/cucumber-report.json")
@ConfigurationParameter(key = "cucumber.publish.quiet", value = "true")
public class CucumberRunnerTest {
}
