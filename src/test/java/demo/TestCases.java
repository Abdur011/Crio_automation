package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.logging.Level;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;

    /*
     * TODO: Write your tests here with testng @Test annotation. 
     * Follow `testCase01` `testCase02`... format or what is provided in instructions
     
    */
   @Test
   public void testCase01() throws InterruptedException
   {
    System.out.println("Testcase01 started");
    driver.get("https://forms.gle/wjPkzeSEk1CM7KgGA");
    WebDriverWait wait =new WebDriverWait(driver, Duration.ofSeconds(10));
    WebElement name = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//input[@type='text'])[1]")));    
    name.sendKeys("Crio Learner");
    WebElement Why_are_you_practicing_Automation =driver.findElement(By.xpath("//textarea [@class='KHxj8b tL9Q4c']"));
    long epoch = System.currentTimeMillis()/1000;
    Why_are_you_practicing_Automation.sendKeys("I want to be the best QA Engineer!" +epoch);
    driver.findElement(By.id("i16")).click();
    List<WebElement> checkboxs= driver.findElements(By.xpath("//span[@class='aDTYNe snByac n5vBHf OIC90c']")); 
    for (WebElement option : checkboxs) {
    String text = option.getText();
    
    if (!text.contains("Springboot")) {
        option.click();
    }
    }
    WebElement choose = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Choose']")));
    choose.click();

    WebElement mrOption = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@role='option' and .//span[text()='Mr']]")));

    JavascriptExecutor js = (JavascriptExecutor) driver;

    js.executeScript("arguments[0].scrollIntoView(true);", mrOption);
    js.executeScript("arguments[0].click();", mrOption);
    
    LocalDate date7daysago = LocalDate.now().minusDays(7);
    DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    String formattedDate = date7daysago.format(dateFormat);

    driver.findElement(By.xpath("//input [@type='date']")).sendKeys(formattedDate);
    
    LocalTime now = LocalTime.now();

    int hour24 = now.getHour();
    int minute = now.getMinute();

    String amPm = (hour24 >= 12) ? "PM" : "AM";
    int hour12 = hour24 % 12;
    if (hour12 == 0) hour12 = 12;
    WebElement hour= driver.findElement(By.xpath("//input[@aria-label='Hour']"));
    hour.sendKeys("07");
    WebElement minutes= driver.findElement(By.xpath("//input [@aria-label='Minute']"));
    minutes.sendKeys("30");
    // WebElement ampmOption = wait.until(
    //     ExpectedConditions.elementToBeClickable(
    //             By.xpath("//span[normalize-space()='AM']/ancestor::div[@role='option']")
    //     )
    // );
    // ampmOption.click();

    // if(amPm.equals("AM"))
    // {
    //     driver.findElement(By.xpath("//span [text()='AM']")).click();
    // }
    // else
    // {
    //     driver.findElement(By.xpath("//span [text()='PM']")).click();
    // }
    driver.findElement(By.xpath("//span [text()='Submit']")).click();
    //WebDriverWait wait =new WebDriverWait(driver, Duration.ofSeconds(10));
    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div [@class='vHW8K']")));

    String success =driver.findElement(By.xpath("//div [@class='vHW8K']")).getText();

    if(success.contains("Thanks for your response"))
    {
        System.out.println("Pass");
    }
    else
    {
        System.out.println("Fail");
    }

    Thread.sleep(9000);
    
   }
  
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

        driver.manage().window().maximize();
    }

    @AfterTest
    public void endTest()
    {
        driver.close();
        driver.quit();

    }
}