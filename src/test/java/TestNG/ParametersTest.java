package TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.*;


public class ParametersTest
{
    private WebDriver driver;

    @Parameters(value = {"browser"})
    @BeforeMethod(alwaysRun = true)
    public void setUp(@Optional("edge") String browser) //kda fl line da hna String browser == value of "browser"
    {
        switch (browser)
        {
            case "chrome":
            driver = new ChromeDriver();
            break;

            default:
            driver = new EdgeDriver();

        }

        driver.manage().window().maximize();
        driver.navigate().to("https://aa-practice-test-automation.vercel.app/");
    }

    @Parameters(value = {"username","password"})
    @Test
    public void validLogInTestCase(@Optional("admin") String username,@Optional("admin") String password)
    {
    By userNameLocator = By.id("inputUsername");
    By passwordLocator = By.id("inputPassword");
    By signInButtonLocator = By.id("loginButton");
    driver.findElement(userNameLocator).sendKeys(username);
    driver.findElement(passwordLocator).sendKeys(password);
    driver.findElement(signInButtonLocator).click();

    Assert.assertEquals(driver.getCurrentUrl(),"https://aa-practice-test-automation.vercel.app/Pages/main.html");
    }


    @AfterMethod(alwaysRun = true)
    public void quit()
    {
       driver.quit();
    }

}
