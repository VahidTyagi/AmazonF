package vahidtyagiacademy.testComponents;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class AmazonRetry implements IRetryAnalyzer {
    int count = 0;
    int maxTry = 1; // You can increase this for more retries

    @Override
    public boolean retry(ITestResult result) {
        if (count < maxTry) {
            count++;
            return true;
        }
        return false;
    }
}