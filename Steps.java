package StepDefinations;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Steps {
    @Before
    public void beforeSenario(){
        System.out.println("This will run before the every Scenario");
    }
    @Given("I want to write a step with precondition")
    public void i_want_to_write_a_step_with_precondition() {
        // Write code here that turns the phrase above into concrete actions
       //throw new io.cucumber.java.PendingException();
        System.out.println("I want to write a step with precondition");
    }
    @Given("some other precondition")
    public void some_other_precondition() {
        // Write code here that turns the phrase above into concrete actions
        //throw new io.cucumber.java.PendingException();
        System.out.println("some other precondition");
    }
    @When("I complete action")
    public void i_complete_action() {
        // Write code here that turns the phrase above into concrete actions
        //throw new io.cucumber.java.PendingException();
        System.out.println("I compete actions");
    }
    @When("some other action")
    public void some_other_action() {
        // Write code here that turns the phrase above into concrete actions
        //throw new io.cucumber.java.PendingException();
        System.out.println("Some other actions");
    }
    @When("yet another action")
    public void yet_another_action() {
        // Write code here that turns the phrase above into concrete actions
        //throw new io.cucumber.java.PendingException();
        System.out.println("Yet another action");
    }
    @Then("I validate the outcomes")
    public void i_validate_the_outcomes() {
        // Write code here that turns the phrase above into concrete actions
       // throw new io.cucumber.java.PendingException();
        System.out.println("I validate the outcomes");
    }
    @Then("check more outcomes")
    public void check_more_outcomes() {
        // Write code here that turns the phrase above into concrete actions
        //throw new io.cucumber.java.PendingException();
        System.out.println("check more outcomes");
    }
    @After
    public void afterScenario(){
        System.out.println("This will run after every scenario");
    }
}
