package TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

@Listeners(ListenersITestMethodTest.class)
public class ListenersITest
{
    private WebDriver driver;

    @BeforeMethod
    public void setUp()
    {
        driver = new EdgeDriver();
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

        softAssert.assertEquals(driver.getCurrentUrl(), "https://aa-practice-test-automation.vercel.app/Pages/main.html");
        softAssert.assertAll();
    }

    @AfterMethod
    public void quit()
    {
        driver.quit();
    }

}


