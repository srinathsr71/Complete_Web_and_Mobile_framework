package pages;
import DriverFactory.DriverManager;
import Utils.ConfigReader;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class BasePage {

    protected WebDriver getDriver() {
        return DriverManager.getDriver();
    }

public void clickOnElement(By element) {
        getDriver().findElement(element).click();
    }

public void hover(By element){
    Actions ac=new Actions(getDriver());
    ac.moveToElement(getDriver().findElement(element)).click().build().perform();
}

public void visibleElement(By element){
    List<WebElement> lk=getDriver().findElements(element);
    for(WebElement er:lk){
        if(er.isDisplayed()){
            er.click();
            return;
        }
    }
    throw new RuntimeException("No visible element found"+element);
}

    public void waitForElement(By element) {
        int waitSec = ConfigReader.getInt("defaultWait", 10);
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(waitSec));
        wait.until(ExpectedConditions.visibilityOfElementLocated(element));
    }

    public void scrollToElement(By element) {
        WebElement webelement = getDriver().findElement(element);
        JavascriptExecutor jsExecutor = (JavascriptExecutor) getDriver();
        jsExecutor.executeScript("arguments[0].scrollIntoView(true);", webelement);
    }

    public void waitFor() {
        try {
            Thread.sleep(5000);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }














}

