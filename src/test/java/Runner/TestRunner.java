package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"stepDefinitions"},
        plugin = {
                "pretty",
                "html:target/cucumber-reports/cucumber.html",   // HTML report
                "json:target/cucumber-reports/cucumber.json",   // JSON report
                "junit:target/cucumber-reports/cucumber.xml"    // JUnit XML
        },
        monochrome = true
       // tags="@PDFTest"

)
public class TestRunner extends AbstractTestNGCucumberTests {
        @Override
        @DataProvider(parallel = true)
        public Object[][] scenarios() {
                return super.scenarios(); // runs scenarios in parallel
        }
}
