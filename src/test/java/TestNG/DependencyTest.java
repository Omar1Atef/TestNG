package TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

public class DependencyTest
{
    private SoftAssert softAssert;
    private WebDriver driver;


    @BeforeMethod
    public void setUp()
    {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://aa-practice-test-automation.vercel.app/");
    }

    @Test
    public void registerTestCase()
    {
        //Assert.fail();
        System.out.println("Register Test Case");
    }


    @Test(dependsOnMethods = "registerTestCase" , alwaysRun = true)
    public void loginTestCase()
    {
        System.out.println("Loin Test Case");
    }

    @AfterMethod
    public void quit()
    {
        driver.quit();
    }

}
