package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import demo.wrappers.Wrappers;

import java.sql.Wrapper;
import java.time.Duration;
import java.util.logging.Level;
// import io.github.bonigarcia.wdm.WebDriverManager;


public class TestCases {
    
    ChromeDriver driver; 
    WebDriverWait wait ;
    
;//
    /*
     * TODO: Write your tests here with testng @Test annotation. 
     * Follow `testCase01` `testCase02`... format or what is provided in instructions
     */
    

     
    /*
     * Do not change the provided methods unless necessary, they will help in automation and assessment
     */
    @BeforeTest
    public void startBrowser()
    {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log"); 
        

        driver = new ChromeDriver(options);
        
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
    }

   @Test
    public void testCase01()throws Exception{
        //Open url
        driver.get("https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");
        String url = driver.getCurrentUrl();
        if(url.toLowerCase().contains("viewform")){
        System.out.println("Opened succesfully : "+url);
        }
        else{
            System.out.println("Google form link failed");
            
        }
       
        //Filling the test box
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='text']"))).sendKeys("Crio Learner");
        
        // Enter the Description and concat with using epoch.
        long epoch = System.currentTimeMillis() / 1000;
        driver.findElement(By.xpath("//textarea[@class='KHxj8b tL9Q4c']"))
                .sendKeys("I want to be the best QA Engineer! : " + epoch);

        // Enter the experience.
        driver.findElement(By.xpath("//span[text()='> 10']")).click();

        // Click the checboxes you've percieved.
        driver.findElement(By.xpath("//span[text()='TestNG']")).click();
        driver.findElement(By.xpath("//span[text()='Selenium']")).click();
        driver.findElement(By.xpath("//span[text()='Java']")).click();
        driver.findElement(By.xpath("//div[@role='option']")).click();
        
        //Choose Gender Male
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='option'][2]"))).click();
    
        //Date 7 days ago, as of today
        Thread.sleep(2000);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='date']"))).sendKeys("2025-08-20");
        
        //Passing 07:30 as time 
        WebElement hourField = driver.findElement(By.xpath(("//input[@aria-label='Hour']")));
        WebElement minField = driver.findElement(By.xpath(("//input[@aria-label='Minute']")));
        hourField.sendKeys("07");
        minField.sendKeys("30");

        //Click on submit
        driver.findElement(By.xpath("//span[text()='Submit']")).click();
        wait.until(ExpectedConditions.urlContains("formResponse"));        
        String successMessage = driver.findElement(By.className("vHW8K")).getText();
        System.out.println(successMessage);
        if(successMessage.toLowerCase().contains("Thanks")){
            System.out.println(successMessage);

        }

    }
    



    @AfterTest
    public void endTest()
    {   
        driver.close();
        driver.quit();

    }
}