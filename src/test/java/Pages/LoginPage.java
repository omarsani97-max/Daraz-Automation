package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class LoginPage {

    @FindBy(xpath= "//a[normalize-space()='Login']")
    WebElement clickOnLogin;
    @FindBy(xpath = "//span[normalize-space()='Google']")
    WebElement googlebutton;
    @FindBy(xpath = "//span[text()='Google']")
    WebElement clikonaccount;
    private WebDriver driver;


    public LoginPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }


    public void login() throws InterruptedException {
        clickOnLogin.click();
        Thread.sleep(4000);
        googlebutton.click();
        Thread.sleep(5000);
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
        WebElement google = wait.until(ExpectedConditions.elementToBeClickable(clikonaccount));
        google.click();

    }
}
