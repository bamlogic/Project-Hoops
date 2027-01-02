public class BoxScoreTest {


	public static void main(String []args) {

		BoxScore stats = new BoxScore();
		BoxScore foulStats = new BoxScore();

		foulStats.recordMissedShotFoulTrip();
		foulStats.recordFreeThrowAttempt(true);
		foulStats.recordFreeThrowAttempt(false);
		foulStats.recordFreeThrowAttempt(true);

		stats.recordTwoPointAttempt(true);
		stats.recordTwoPointAttempt(false);
		stats.recordTwoPointAttempt(true);

		stats.recordThreePointAttempt(false);
		stats.recordThreePointAttempt(true);
		stats.recordThreePointAttempt(false);
		stats.recordThreePointAttempt(false);

		TestUtils.checkInt("2 Pointers Made", stats.getTwoPointsMade(), 2);
		TestUtils.checkInt("2 Pointers Attempted", stats.getTwoPointsAttempted(), 3);
		TestUtils.checkInt("3 Pointers Made", stats.getThreePointsMade(), 1);
		TestUtils.checkInt("3 Pointers Attempted", stats.getThreePointsAttempted(), 4);
		TestUtils.checkInt("FGM", stats.getFieldGoalsMade(), 3);
		TestUtils.checkInt("FGA", stats.getFieldGoalsAttempted(), 7);
		TestUtils.checkDouble("FG%", stats.getFieldGoalPercentage(), 42.86);
		TestUtils.checkDouble("2PT%", stats.getTwoPointPercentage(), 66.67);
		TestUtils.checkDouble("3PT%", stats.getThreePointPercentage(), 25.00);
		TestUtils.checkInt("Total Points", stats.getTotalPoints(), 7);

		TestUtils.checkInt("FTM", foulStats.getFreeThrowsMade(), 2);
		TestUtils.checkInt("FTA", foulStats.getFreeThrowsAttempted(), 3);
		TestUtils.checkDouble("FT%", foulStats.getFreeThrowPercentage(), 66.67);
		TestUtils.checkInt("Missed shot foul trips", foulStats.getMissedShotFoulTrips(), 1);
		TestUtils.checkInt("Total Points", foulStats.getTotalPoints(), 2);
		TestUtils.checkInt("FGM", foulStats.getFieldGoalsMade(), 0);
		TestUtils.checkInt("FGA", foulStats.getFieldGoalsAttempted(), 0);
	}
}