package testrunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(tags=" ", features= {"src/test/resource/features"},
glue= {"stepdefinations"},
plugin= {"pretty", "html:target/Srasysapplicationreport"})
public class TestRunner extends AbstractTestNGCucumberTests {

}
