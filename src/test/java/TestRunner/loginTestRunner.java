package TestRunner;

import Config.Setup;
import Pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;
import org.testng.annotations.Test;

public class loginTestRunner extends Setup {
    @Test

public void dolonginwithvalidinfo() throws InterruptedException {
    LoginPage dologin= new LoginPage(driver);
    dologin.login();
    Thread.sleep(2000);
}

}
