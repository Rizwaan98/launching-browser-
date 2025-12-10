package selenium1;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class launching {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // open Amazon
        driver.get("https://www.amazon.in/");
        Thread.sleep(5000); // small wait for page to start loading
        //classname
        
        driver.findElement(By.className("a-button-text")).click();
       //id
         boolean  displayed=driver.findElement(By.id("nav-logo-sprites")).isDisplayed();
         System.out.println("logo is displayed"+ displayed);
      
        // getting title and verifying
        String title = driver.getTitle();
        System.out.println(title);

        if (title.contains("Amazon.in")) {
            System.out.println("Passed");
        } else {
            System.out.println("Failed");
        }

         

        // close browser
        driver.quit();
    }
}
