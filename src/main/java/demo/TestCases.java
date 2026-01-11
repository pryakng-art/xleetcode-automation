package demo;

import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

import javax.xml.namespace.QName;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.time.Duration;
import org.openqa.selenium.JavascriptExecutor;



public class TestCases {
    ChromeDriver driver;

    public TestCases() {
        /*initializing testcases */
        System.out.println("Constructor: TestCases");

        WebDriverManager.chromedriver().timeout(30).setup();
        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        // Set log level and type
        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);

        // Set path for log file
        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "chromedriver.log");

        driver = new ChromeDriver(options);

        // Set browser to maximize and wait
        driver.manage().window().maximize();
       // driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
       driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

    }

    public void endTest() {
        System.out.println("End Test: TestCases");
        driver.close();
        driver.quit();

    }

    public void testCase01() {
        System.out.println("Start Test case: testCase01");
        driver.get("https://leetcode.com/");
        String currentURL = driver.getCurrentUrl();
        if (currentURL.contains("leetcode")) {
 System.out.println("COMMAND: leetcode");
    System.out.println("RESPONSE: Navigate");
            //System.out.println("URL contains leetcode");
        } else {
            System.out.println("URL not contains leetcode");
        }
        System.out.println("end Test case: testCase01");
    }
    public void testCase02() {
        System.out.println("Start Test case: testCase02");
        WebElement questionLink = driver.findElement(By.xpath("//p[contains(text(),'View Questions ')]"));
        questionLink.click();

        String currentURL = driver.getCurrentUrl();
        if (currentURL.contains("problemset")) {
            System.out.println("URL contains problemset");
        } else {
            System.out.println("URL not contains problemset");
        }

        System.out.println(" --------------------------------------------------- ");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
                By.xpath("//a[contains(@class,'group flex flex-col rounded-[8px]')]")));
        List<WebElement> questionTitle = driver.findElements(By.xpath(
                "//a[contains(@class,'group flex flex-col rounded-[8px]')]"));
        for (int i = 1; i < Math.min(6, questionTitle.size()); i++) {
            System.out.println(questionTitle.get(i).getText().trim());
        }

        System.out.println(" --------------------------------------------------- ");

        for (int i = 1; i < Math.min(6, questionTitle.size()); i++) {
            WebElement question = driver.findElements(By.xpath(
                    "//a[contains(@class,'group flex flex-col rounded-[8px]')]")).get(i);
            question.click();
            System.out.println("Opened: " + i + "  :" + driver.getTitle());
            driver.navigate().back();
        }

        System.out.println(" --------------------------------------------------- ");

        WebElement twoSumElement = driver.findElement(By.xpath("//div[text()='1. Two Sum']"));
        if (twoSumElement.getText().contains("Two Sum")) {
            System.out.println("First question is 'Two Sum'.");
        } else {
            System.out.println("First question is not 'Two Sum'.");
        }

        System.out.println("end Test case: testCase02");
    }

    public void testCase03() throws InterruptedException {
        /* //System.out.println("Start TestCase:testCase03");
        driver.get("https://leetcode.com");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        WebElement viewq = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("View Questions")));
        viewq.click();
        WebElement twosum = wait.until(ExpectedConditions
                .elementToBeClickable(By.xpath("//a[@href='/problems/two-sum']//div[contains(text(),'Two Sum')]")));
        twosum.click();
        wait.until(ExpectedConditions.urlContains("problems/two-sum"));
        String actUrl = driver.getCurrentUrl();

        if (actUrl.contains("problems/two-sum/description/")) {
            System.out.println("Two-Sum Problem page is launched and TestCase03 is passed");
        } else {
            throw new RuntimeException("TestCase03 failed: Two-sum problem page is not launched");
        } */
       System.out.println("Start Test case: testCase03");

        WebElement twoSumProblem = driver
                .findElements(By.xpath("//a[contains(@class,'group flex flex-col rounded-[8px]')]")).get(1);
        twoSumProblem.click();

        String currentURL = driver.getCurrentUrl();
        if (currentURL.contains("two-sum")) {
            System.out.println("Test Passed: URL contains 'two-sum'.");
        } else {
            System.out.println("Test Failed: URL does not contain 'two-sum'.");
        }

        System.out.println("end Test case: testCase03");
    }

    public void testCase04() {
    System.out.println("Start TestCase:testCase04");

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

    // Directly open submissions page (MOST STABLE)
    driver.get("https://leetcode.com/problems/two-sum/submissions/");
    wait.until(ExpectedConditions.urlContains("submissions"));

    // Get the login message text
    WebElement loginText = wait.until(
        ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//*[contains(text(),'Register or Log in')]")
        )
    );

    String text = loginText.getText();
    System.out.println("The message is : " + text);
    if (text.contains("Register or Log in")) {
            System.out.println("Register or Login msg display");
        } else {
            System.out.println("Register or Login msg is not display");
        }

    // Validation (for safety)
  // if (!text.contains("Register or Log in")) {
       // throw new RuntimeException("Register or Log in message not displayed");
   // }

    //System.out.println(" msg displayed");
    System.out.println("end Test case: testCase04");
}


}
