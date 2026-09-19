package real.api.hybridFramework.Context;

import real.api.hybridFramework.TestData.TestData;

public class TestContext {
    private static TestData testData;

    public static TestData getTestData() {
        return testData;
    }

    public static void setTestData(TestData data) {
        testData = data;
    }
}
