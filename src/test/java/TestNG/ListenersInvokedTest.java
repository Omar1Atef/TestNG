package TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

@Listeners(ListenersInvokedMethodTest.class)
public class ListenersInvokedTest
{
    private WebDriver driver;

    @BeforeMethod
    public void setUp()
    {
        driver = new  EdgeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://aa-practice-test-automation.vercel.app/");
    }


    @Test
    public void softAssertValidLogInTestCase()
    {
        By userNameLocator = By.id("inputUsername");
        By passwordLocator = By.id("inputPassword");
        By signInButtonLocator = By.id("loginButton");
        driver.findElement(userNameLocator).sendKeys("admin");
        driver.findElement(passwordLocator).sendKeys("admin");
        driver.findElement(signInButtonLocator).click();

        SoftAssert softAssert = new SoftAssert();

        softAssert.assertEquals(driver.getCurrentUrl(),"https://aa-practice-test-automation.vercel.app/Pages/main.html");
        softAssert.assertAll();
    }


    @AfterMethod
    public void quit()
    {
        driver.quit();
    }
}
