package TestNG;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


public class LogsTest
{
//    public static Logger logger = LogManager.getLogger(Thread.currentThread().getStackTrace()[2].toString());
    private WebDriver driver;

    @BeforeMethod
    public void setUp()
    {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://aa-practice-test-automation.vercel.app/");
    }


    @Test
    public void inValidLogInTestCase()
    {
        LoggerUtility.logger.info("Test Case Started");
        By userNameLocator = By.id("inputUsername");
        By passwordLocator = By.id("inputPassword");
        By signInButtonLocator = By.id("loginButton");
        driver.findElement(userNameLocator).sendKeys("admin");
        LoggerUtility.logger.info("admin is entered in username field");
        driver.findElement(passwordLocator).sendKeys("adminn");
        LoggerUtility.logger.info("admin is entered in password field");
        driver.findElement(signInButtonLocator).click();
        LoggerUtility.logger.info("Sign in Button is clicked");

        driver.switchTo().alert().accept();

        boolean expected= driver.getCurrentUrl().equals("https://aa-practice-test-automation.vercel.app/Pages/main.html");
        LoggerUtility.logger.warn("Value : " + expected);
        Assert.assertTrue(expected);

    }

    @AfterMethod
    public void quit()
    {
        driver.quit();
    }

}
