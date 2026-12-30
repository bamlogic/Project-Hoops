public class ExpectedValueTest {
	public static void main(String []args) {

		Team testTeam = new Team("Test Team", 0.75, 0.25, 0.50, 0.10, 0.50);

		int possessions = 100;

        TestUtils.checkDouble("Make Probability", ExpectedValue.calculateMakeProbability(testTeam), 0.50);
        TestUtils.checkDouble("Rebound Probability", ExpectedValue.calculateReboundProbability(testTeam), 0.25);
        TestUtils.checkDouble("Expected FGA", ExpectedValue.calculateExpectedFGA(testTeam, possessions), 120.0);
        TestUtils.checkDouble("Expected OREB", ExpectedValue.calculateExpectedOreb(testTeam, possessions), 30.0);
        TestUtils.checkDouble("Expected PTS", ExpectedValue.calculateExpectedPoints(testTeam, possessions), 135.0);
	}
}