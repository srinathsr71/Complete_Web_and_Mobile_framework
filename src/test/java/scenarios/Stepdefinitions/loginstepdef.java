package scenarios.Stepdefinitions;

import Context.ScenarioObjects;
import Context.TestContext;
import io.cucumber.java.en.Given;
import org.openqa.selenium.remote.RemoteWebDriver;

public class loginstepdef {
    private final ScenarioObjects sco;
    public loginstepdef(ScenarioObjects scenarioObjects){

        this.sco=scenarioObjects;
    }

    @Given("user is opening browser")
    public void userIsOpeningBrowser() {
        System.out.println("the browser is navigating to particular url");

    }



}
