package TestNG;

import org.testng.annotations.*;

@Test
public class AnnotationsTest
{
    int i=0;

    @BeforeSuite
    public void beforeSuite()
    {
        System.out.println("Before Suite");
    }

    @BeforeTest
    public void beforeTest()
    {
        System.out.println("Before Test");
    }

    @BeforeClass
    public void beforeClass()
    {
        System.out.println("Before Class");
    }

    @BeforeMethod
    public void beforeTests()
    {
        i++;
        System.out.println("Before Test Case " + i);
    }

//    @Test
    public void testCase1()
    {
        System.out.println("Test Case 1");

    }

//    @Test
    public void testCase2()
    {
        System.out.println("Test Case 2");
    }

    @AfterMethod
    public void afterMethod()
    {
        System.out.println("After Test Case " + i);
    }

    @AfterClass
    public void afterClass()
    {
        System.out.println("After Class");
    }

    @AfterTest
    public void afterTest()
    {
        System.out.println("After Test");
    }

    @AfterSuite
    public void afterSuite()
    {
        System.out.println("After Suite");
    }

}
