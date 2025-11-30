package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Set;

public class LoginPage {

    @FindBy(xpath= "//a[normalize-space()='Login']")
    WebElement clickOnLogin;

    @FindBy(xpath = "//span[normalize-space()='Google']")
    WebElement googlebutton;

    @FindBy(xpath = "//div[@role='listitem'][.//div[contains(text(),'@')]]")
    WebElement googleAccount;



    private WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;  // FIXED
        PageFactory.initElements(driver, this);
    }

    public void login() throws InterruptedException {

        clickOnLogin.click();
        Thread.sleep(3000);

        googlebutton.click();
        Thread.sleep(3000);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // ========== STEP 1: SWITCH TO GOOGLE POPUP WINDOW ==========
        String parent = driver.getWindowHandle();
        for (String win : driver.getWindowHandles()) {
            if (!win.equals(parent)) {
                driver.switchTo().window(win);
                break;
            }
        }

        // ========== STEP 2: FIND AND SWITCH INTO GOOGLE IFRAME ==========
        List<WebElement> frames = driver.findElements(By.tagName("iframe"));
        System.out.println("Iframe count: " + frames.size());

        boolean switched = false;

        for (int i = 0; i < frames.size(); i++) {
            try {
                driver.switchTo().frame(frames.get(i));
                // Check if Google account list exists here
                if (driver.findElements(By.xpath("//div[@role='listitem']")).size() > 0) {
                    System.out.println("Switched to frame index: " + i);
                    switched = true;
                    break;
                }
                driver.switchTo().defaultContent(); // go back and try next frame
            } catch (Exception e) {
                driver.switchTo().defaultContent();
            }
        }

        if (!switched) {
            throw new RuntimeException("Google iframe NOT found!");
        }

        // ========== STEP 3: CLICK GOOGLE ACCOUNT ROW ==========
        By accountRow = By.xpath("(//div[@role='listitem'])[1]");

        WebElement acc = wait.until(ExpectedConditions.elementToBeClickable(accountRow));
        acc.click();
    }

}
