package Base;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import Base.driverFactory;
import Utils.captureScreenshot;

public class TestListener implements ITestListener {

	// Called before any test method starts
	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("[INFO] Test Started: " + result.getName());
		captureScreenshot.captureScreenshot(driverFactory.getDriver(), result.getName() + "_Start");
	}

	// Called when a test method succeeds
	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("[INFO] Test Passed: " + result.getName());
		captureScreenshot.captureScreenshot(driverFactory.getDriver(), result.getName() + "_Success");
	}

	// Called when a test method fails
	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println("[ERROR] Test Failed: " + result.getName());
		captureScreenshot.captureScreenshot(driverFactory.getDriver(), result.getName() + "_Failure");
	}

	// Called when a test method is skipped
	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println("[WARN] Test Skipped: " + result.getName());
		captureScreenshot.captureScreenshot(driverFactory.getDriver(), result.getName() + "_Skipped");
	}

	// Called before any tests in this suite are run
	@Override
	public void onStart(ITestContext context) {
		System.out.println("[INFO] Test Suite Started: " + context.getName());
	}

	// Called after all tests in this suite have run
	@Override
	public void onFinish(ITestContext context) {
		System.out.println("[INFO] Test Suite Finished: " + context.getName());
	}

	// Called for tests that fail but within success percentage
	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		System.out.println("[WARN] Test Failed But Within Success %: " + result.getName());
		captureScreenshot.captureScreenshot(driverFactory.getDriver(), result.getName() + "_PartialFailure");
	}
}
