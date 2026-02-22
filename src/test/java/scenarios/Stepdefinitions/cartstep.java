package scenarios.Stepdefinitions;

import Context.ScenarioObjects;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class cartstep {
    private  final ScenarioObjects scobj;

    public cartstep(ScenarioObjects scenarioObjects){

        this.scobj=scenarioObjects;
    }
    @Given("user click on products")
    public void userClickOnProducts() throws InterruptedException {
        scobj.getCartPage().clickproduct();
    }

    @When("user click on add to cart")
    public void userClickOnAddToCart() {
        System.out.println("the product link is click successfully");
        scobj.getCartPage().clickAddCart();
    }

    @Then("User click on cart link")
    public void userClickOnCartLink() {

    }
}
