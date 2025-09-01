package TestRunner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(features = "C:\\Users\\mohd.shariq\\IdeaProjects\\HooksProject\\Feature3\\Hooks.feature",glue ={"StepDefinations"},
        monochrome = true )

public class Runner {
}
