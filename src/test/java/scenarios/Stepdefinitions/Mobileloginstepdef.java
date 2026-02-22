package scenarios.Stepdefinitions;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import pages.jdetailspage;

import java.io.IOException;

public class Mobileloginstepdef {

    @Given("user click on select button")
    public void userClickOnSelectButton() throws Exception {
        System.out.println("the language selection select");
        new jdetailspage().clicknextbutton();

    }

    @When("user enter mobile number and get OTP")
    public void userEnterMobileNumberAndGetOTP() throws IOException, InterruptedException {
//        jdetailspage.waitFor();
        System.out.println("the mobile number is entered");
        new jdetailspage().clickenterNumber();
    }


}
