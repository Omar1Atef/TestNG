package TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class GroupingTest
{
    private SoftAssert softAssert;
    private WebDriver driver;


    @BeforeMethod(alwaysRun = true)
    public void setUp()
    {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://aa-practice-test-automation.vercel.app/");
    }

    @Test(groups = {"Smoke","Broken"})
    public void hardAssertValidLogInTestCase()
    {
        By userNameLocator = By.id("inputUsername");
        By passwordLocator = By.id("inputPassword");
        By signInButtonLocator = By.id("loginButton");
        driver.findElement(userNameLocator).sendKeys("admin");
        driver.findElement(passwordLocator).sendKeys("admin");
        driver.findElement(signInButtonLocator).click();

        Assert.assertEquals(driver.getCurrentUrl(),"https://aa-practice-test-automation.vercel.app/Pages/main.html");

    }


    @Test(groups = {"Regression"})
    public void softAssertValidLogInTestCase()
    {
        By userNameLocator = By.id("inputUsername");
        By passwordLocator = By.id("inputPassword");
        By signInButtonLocator = By.id("loginButton");
        driver.findElement(userNameLocator).sendKeys("admin");
        driver.findElement(passwordLocator).sendKeys("admin");
        driver.findElement(signInButtonLocator).click();

        softAssert = new SoftAssert();

        softAssert.assertEquals(driver.getCurrentUrl(),"https://aa-practice-test-automation.vercel.app/Pages/main.html");
        softAssert.assertAll();

    }


    @Test(groups = {"Regression","Broken"})
    public void inValidLogin()
    {
        By userNameLocator = By.id("inputUsername");
        By passwordLocator = By.id("inputPassword");
        By signInButtonLocator = By.id("loginButton");
        driver.findElement(userNameLocator).sendKeys("admin");
        driver.findElement(passwordLocator).sendKeys("adminn");
        driver.findElement(signInButtonLocator).click();

        driver.switchTo().alert().accept();

        Assert.assertNotEquals(driver.getCurrentUrl(),"https://aa-practice-test-automation.vercel.app/Pages/main.html");
    }

    @AfterMethod(alwaysRun = true)
    public void quit()
    {
        driver.quit();
    }
}
