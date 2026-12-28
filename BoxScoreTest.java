public class BoxScoreTest {

	private static void checkInt(String testName, int actual, int expected) {
		if(actual == expected) {
			System.out.println("PASS - " + testName);
		} else {
			System.out.println("Fail - " + testName);
			System.out.println("Expected: " + expected);
			System.out.println("Actial: " + actual);
		}
	}

	private static void checkDouble(String testName, double actual, double expected) {
		double tolerance = 0.005;

		if(Math.abs(actual - expected) < tolerance) {
			System.out.println("PASS - " + testName);
		} else {
			System.out.println("Fail - " + testName);
			System.out.println("Expected: " + expected);
			System.out.println("Actual: " + actual);
		}
	}

	public static void main(String []args) {

		BoxScore stats = new BoxScore();

		stats.recordTwoPointAttempt(true);
		stats.recordTwoPointAttempt(false);
		stats.recordTwoPointAttempt(true);

		stats.recordThreePointAttempt(false);
		stats.recordThreePointAttempt(true);
		stats.recordThreePointAttempt(false);
		stats.recordThreePointAttempt(false);

		checkInt("2 Pointers Made", stats.getTwoPointsMade(), 2);
		checkInt("2 Pointers Attempted", stats.getTwoPointsAttempted(), 3);
		checkInt("3 Pointers Made", stats.getThreePointsMade(), 1);
		checkInt("3 Pointers Attempted", stats.getThreePointsAttempted(), 4);
		checkInt("FGM", stats.getFieldGoalsMade(), 3);
		checkInt("FGA", stats.getFieldGoalsAttempted(), 7);
		checkDouble("FG%", stats.getFieldGoalPercentage(), 42.86);
		checkDouble("2PT%", stats.getTwoPointPercentage(), 66.67);
		checkDouble("3PT%", stats.getThreePointPercentage(), 25.00);
		checkInt("Total Points", stats.getTotalPoints(), 7);
	}
}