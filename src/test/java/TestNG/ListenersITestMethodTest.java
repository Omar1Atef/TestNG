package TestNG;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ListenersITestMethodTest implements ITestListener
{

    public void onTestSuccess(ITestResult result)
    {
        System.out.println("Success");
    }

    public void onTestFailure(ITestResult result)
    {
        System.out.println("Failure");
    }

    public void onTestStart(ITestResult result)
    {
        System.out.println(result.getTestName());
    }

    public void onStart(ITestContext context)
    {
        System.out.println(context.getName() + " Started");
    }

    public void onFinish(ITestContext context)
    {
        System.out.println(context.getName() + " Finished");
    }

}
