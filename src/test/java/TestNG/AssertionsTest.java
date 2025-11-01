package TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

//@Test(enabled = false)
//@Ignore
public class AssertionsTest
{
    private WebDriver driver;

    @BeforeMethod
    public void setUp()
    {
        driver = new  EdgeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://aa-practice-test-automation.vercel.app/");
    }

    @Test(priority = 3 , enabled = true)
    public void hardAssertValidLogInTestCase()
    {
        By userNameLocator = By.id("inputUsername");
        By passwordLocator = By.id("inputPassword");
        By signInButtonLocator = By.id("loginButton");
        driver.findElement(userNameLocator).sendKeys("admin");
        driver.findElement(passwordLocator).sendKeys("admin");
        driver.findElement(signInButtonLocator).click();

//        Assert.assertEquals(driver.getCurrentUrl(),"https://aa-practice-test-automation.vercel.app/Pages/main.html");

        boolean expected= driver.getCurrentUrl().equals("https://aa-practice-test-automation.vercel.app/Pages/main.html");
        Assert.assertTrue(expected);
        //int x = 5;  // Actual value
        //boolean result = (x == 10); // Check if x equals 10
    }

//    @Ignore
    @Test(priority = 2)
    public void softAssertValidLogInTestCase()
    {
        By userNameLocator = By.id("inputUsername");
        By passwordLocator = By.id("inputPassword");
        By signInButtonLocator = By.id("loginButton");
        driver.findElement(userNameLocator).sendKeys("admin");
        driver.findElement(passwordLocator).sendKeys("admin");
        driver.findElement(signInButtonLocator).click();

        SoftAssert softAssert = new SoftAssert();

        softAssert.assertEquals(driver.getCurrentUrl(),"https://www.google.com.eg/","Google Assertion"); //fail
        softAssert.assertEquals(driver.getCurrentUrl(),"https://www.bing.com/","Bing Assertion"); //fail
        softAssert.assertEquals(driver.getCurrentUrl(),"https://aa-practice-test-automation.vercel.app/Pages/main.html");
        softAssert.assertAll();

    }

//    @Ignore
    @Test(priority = 1)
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

    @AfterMethod
    public void quit()
    {
        driver.quit();
    }

}
