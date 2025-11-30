package Config;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import java.sql.Driver;
import java.time.Duration;

public class Setup {

    public WebDriver driver;
    @BeforeTest
    public void startbrowser(){
    driver= new ChromeDriver();
        driver.get("https://www.daraz.com.bd/?spm=a2a0e.searchlist.header.dhome.4cf97ff1MSW17O#?");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

    }
   @AfterTest
   public void closebrowser() throws InterruptedException {
        Thread.sleep(1000);
   driver.quit();
   }
}