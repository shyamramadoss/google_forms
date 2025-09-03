package demo.wrappers;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.sql.Wrapper;
import java.time.Duration;

public class Wrappers {
    ChromeDriver driver;
    WebDriverWait wait;

    public Wrappers(ChromeDriver driver) {
            // this.driver = driver;
            // this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        }
        
    // public boolean fillDetails(String input1, String input2  ){
    //     boolean status;

    //     driver.findElement(By.xpath("//input[@type='text']")).sendKeys(input1);
    //     driver.findElement(By.xpath("//textarea[@class='KHxj8b tL9Q4c']")).sendKeys("I want to be the best QA Engineer!");
    //     return true;

    // }
}
    /*
     * Write your selenium wrappers here
     */



