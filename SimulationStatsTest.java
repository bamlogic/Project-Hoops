public class SimulationStatsTest {

	public static void main(String [] args) {

		SimulationStats stats = new SimulationStats();
		stats.recordGame(100, true);
		stats.recordGame(101, false);

	TestUtils.checkLong("Total Points", stats.getTotalPoints(), 201L);
	TestUtils.checkInt("Games Played", stats.getGamesPlayed(), 2);
	TestUtils.checkInt("Wins", stats.getWins(), 1);
	TestUtils.checkLong("Sum of Squares", stats.getSumOfSquares(), 20201L);
	TestUtils.checkDouble("PPG", stats.getPPG(), 100.5);
	TestUtils.checkDouble("Win%", stats.getWinPercentage(), 50.0);
	TestUtils.checkDouble("Variance", stats.getVariance(), 0.25);
	TestUtils.checkDouble("Standard Deviation", stats.getStandardDeviation(), 0.5);
	}
}