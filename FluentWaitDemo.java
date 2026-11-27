package drag;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

public class FluentWaitDemo {

    public static void main(String[] args) {
        
        
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        
       
        driver.get("https://www.hyrtutorials.com/p/waits-demo.html");
        
     
        driver.findElement(By.xpath("//*[@id=\"btn1\"]")).click();
        
        Wait<WebDriver> wait = new FluentWait<WebDriver>(driver)
                .withTimeout(Duration.ofSeconds(30))
                .pollingEvery(Duration.ofSeconds(2))
                .ignoring(NoSuchElementException.class);
        
        WebElement helloText = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("txt1")));
        
        System.out.println("Element mil gaya: " + helloText.getText());
        
       
        driver.quit();
    }
}
