package pages;

import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;

import java.io.IOException;

public class jdetailspage extends MobileBasePage{

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Enable notifications now\"]")
    private WebElement turnonNotificaion;

    @AndroidFindBy(id = "com.android.permissioncontroller:id/permission_allow_button")
    private  WebElement allownotify;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Select\"]")
    private WebElement lanselection;

    @AndroidFindBy(xpath = "//android.widget.EditText")
    private WebElement mnum;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Get OTP\"]")
    private WebElement otpclick;

    @AndroidFindBy(id = "com.google.android.gms:id/cancel")
    private WebElement numselection;

    @AndroidFindBy(xpath = "//android.widget.EditText")
    private WebElement entermnum;

    @AndroidFindBy(id = "jodii.app:id/tvsubmit")
    private WebElement submitbtn;

    @AndroidFindBy(xpath = "//android.widget.RadioGroup[@resource-id=\"CREATEDBY\"]/android.view.View[4]")
    private WebElement selection;

    @AndroidFindBy(xpath = "//android.widget.EditText")
    private WebElement entertxt;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Submit\"]")
    private WebElement sbtn;

    @AndroidFindBy(xpath = "//android.widget.RadioButton[@resource-id=\"ion-rb-7\"]")
    private WebElement selectionoption;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Next\"]")
    private WebElement cnext;

    @AndroidFindBy(xpath = "(//android.widget.RadioButton[@text=\"1994\"])[1]")
    private WebElement selectdate;

    @AndroidFindBy(xpath = "//android.widget.RadioButton[@resource-id=\"3\"]")
    private WebElement smonth;

    @AndroidFindBy(xpath = "//android.widget.RadioButton[@resource-id=\"1\"]")
    private WebElement sdate;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Next\"]")
    private WebElement nxtbtn;


    @AndroidFindBy(xpath = "(//android.widget.RadioButton[@text=\"Average (5'4 - 5'6 ft)\"])[1]")
    private WebElement heightselection;

    @AndroidFindBy(xpath = "//android.widget.RadioButton[@resource-id=\"1\"]")
    private WebElement sfood;

//    @AndroidFindBy(xpath = "(//android.widget.RadioButton[@text=\"Telugu\"])[1]")
//    private WebElement slan;
    @AndroidFindBy(xpath = "(//android.widget.RadioButton[@text=\"Telugu\"])[2]")
    private WebElement slan;


    private String slan1="Telugu";

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Next\"]")
    private WebElement sbtnnxt;


    @AndroidFindBy(xpath = "(//android.widget.RadioButton[@text=\"Andhra Pradesh\"])[1]")
    private WebElement state;

    @AndroidFindBy(xpath = "(//android.widget.RadioButton[@text=\"Anantapur\"])[1]")
    private WebElement dis;

    @AndroidFindBy(xpath="//android.widget.Button[@text=\"Next\"]")
    private WebElement ssnxtbtn;

    @AndroidFindBy(xpath = "(//android.widget.RadioButton[@text=\"Bachelor's Degree\"])[1]")
    private WebElement sedu;

    @AndroidFindBy(xpath = "(//android.widget.RadioButton[@text=\"Working in a Private Company\"])[1]")
    private WebElement sworking;

    @AndroidFindBy(xpath = "//android.widget.RadioButton[@resource-id=\"6\"]")
    private WebElement ssal;

    @AndroidFindBy(xpath = "//android.widget.RadioButton[@resource-id=\"1\"]")
    private WebElement srel;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Next\"]")
    private WebElement snxtrbtn;

//    @AndroidFindBy(xpath = "(//android.widget.RadioButton[@text=\"Devanga\"])[1]")
//    private WebElement scaste;

    @AndroidFindBy(xpath = "(//android.widget.RadioButton[@text=\"Devanga\"])[2]")
    private WebElement scaste;

    private String scaste1="Devang Koshthi";


    @AndroidFindBy(xpath = "//android.widget.RadioButton[@resource-id=\"2268\"]")
    private WebElement subcates;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Submit\"]")
    private WebElement subbtn;



    public void clicknextbutton() throws Exception {
        //System.out.println("enter into click next button");
       // clearAppPackage(new ConfigLoader().getProperty("androidAppPackage"));
        //launchApp();
        //click(turnonNotificaion);
        //click(allownotify);
        waitFor();
        click(lanselection,"language selected");


    }

    public void clickenterNumber() throws IOException, InterruptedException {
        waitFor();
        click(entermnum,"mobilenumber field click");
        sendKeys(entermnum,getMobileNumber());
        click(otpclick,"otpbutton is click");
        waitFor();
        closeApp();
    }

//    public void clickbtn(){
//        click(mnum);
//        waitFor();
//        click(numselection);
//        waitFor();
//        click(mnum);
//        sendKeys(entermnum,getMobileNumber());
//        waitFor();
//        click(submitbtn);
//    }

//    public void selectprofile(String name){
//        click(selection);
//        waitFor();
//        click(entertxt);
//        sendKeys(entertxt,name);
//        waitFor();
//        click(sbtn);
//    }
//    public void selectmarital(){
//        click(selectionoption);
//        waitFor();
//        click(cnext);
//    }
//    public void selectdob(){
//        waitFor();
//        click(selectdate);
//        waitFor();
//        click(smonth);
//        waitFor();
//        click(sdate);
//        waitFor();
//        click(nxtbtn);
//    }
//    public void selecthegiht(){
//        click(heightselection);
//        waitFor();
//        click(sfood);
//        waitFor();
//       // scrollToElementByText(slan1);
//        scrollToElementByText("Telugu",20);
//        waitFor();
//        click(slan);
//        waitFor();
//        click(sbtnnxt);
//    }
//    public void selectlocation(){
//        click(state);
//        click(dis);
//        click(ssnxtbtn);
//    }
//    public void selectedu(){
//        click(sedu);
//        click(sworking);
//        click(ssal);
//        waitFor();
//    }
//    public void selectreligion(){
//        waitFor();
//        click(srel);
//        waitFor();
//        click(snxtrbtn);
//        waitFor();
//
//    }
//    public void selectcaste(){
//       // scrollToElementByText("(//android.widget.RadioButton[contains(@text, 'Koshthi')])[2]");
////        scrollToTextUsingMobileScroll(driver ,"Devang Koshthi");
//        scrollToElementByText("Devanga",10);
//        waitFor();
//        click(scaste);
//        //waitFor();
//       // click(subcates);
//        click(subbtn);
//        waitFor();
//    }














}
