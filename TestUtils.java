public class TestUtils {

	public static void checkInt(String testName, int actual, int expected) {
		if(actual == expected) {
			System.out.println("PASS - " + testName);
		} else {
			System.out.println("Fail - " + testName);
			System.out.println("Expected: " + expected);
			System.out.println("Actual: " + actual);
		}
	}

	public static void checkDouble(String testName, double actual, double expected) {
		double tolerance = 0.005;

		if(Math.abs(actual - expected) < tolerance) {
			System.out.println("PASS - " + testName);
		} else {
			System.out.println("Fail - " + testName);
			System.out.println("Expected: " + expected);
			System.out.println("Actual: " + actual);
		}

	}

	public static void checkLong(String testName, long actual, long expected) {
		if (actual == expected) {
			System.out.println("PASS - " + testName);
		} else {
			System.out.println("Fail - " + testName);
			System.out.println("Expected: " + expected);
			System.out.println("Actual: " + actual);
		}
	}
}