package TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class ParallelLocalThreadTest
{
    ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();

    @Parameters(value = {"browser"})
    @BeforeMethod(alwaysRun = true)
    public void setUp(@Optional("edge") String browser)
    {
        switch (browser)
        {
            case "chrome":
                driverThreadLocal.set(new ChromeDriver());
                break;

            default:
                driverThreadLocal.set(new EdgeDriver());

        }

        driverThreadLocal.get().manage().window().maximize();
        driverThreadLocal.get().navigate().to("https://aa-practice-test-automation.vercel.app/");
    }


    @Test
    public void validLogInTestCase()
    {
        By userNameLocator = By.id("inputUsername");
        By passwordLocator = By.id("inputPassword");
        By signInButtonLocator = By.id("loginButton");
        driverThreadLocal.get().findElement(userNameLocator).sendKeys("admin");
        driverThreadLocal.get().findElement(passwordLocator).sendKeys("admin");
        driverThreadLocal.get().findElement(signInButtonLocator).click();

        Assert.assertEquals(driverThreadLocal.get().getCurrentUrl(),"https://aa-practice-test-automation.vercel.app/Pages/main.html");
    }


    @Test
    public void validLogInTestCase2()
    {
        By userNameLocator = By.id("inputUsername");
        By passwordLocator = By.id("inputPassword");
        By signInButtonLocator = By.id("loginButton");
        driverThreadLocal.get().findElement(userNameLocator).sendKeys("admin");
        driverThreadLocal.get().findElement(passwordLocator).sendKeys("admin");
        driverThreadLocal.get().findElement(signInButtonLocator).click();

        Assert.assertEquals(driverThreadLocal.get().getCurrentUrl(),"https://aa-practice-test-automation.vercel.app/Pages/main.html");
    }

    @AfterMethod(alwaysRun = true)
    public void quit()
    {
        driverThreadLocal.get().quit();
        driverThreadLocal.remove();
    }
}
