public class SimulationRunnerTest {

	public static void main(String[]args) {

		Team perfectTwos = new Team("Perfect Twos", 1.0, 0.0, 0.0, 0.0, 0.0);
		Team perfectThrees = new Team("Perfect Threes", 0.0, 1.0, 1.0, 0.0, 0.0);

		Game game = new Game(perfectTwos, perfectThrees, 100);

		SimulationRunner runner = new SimulationRunner(game);

		runner.runGames(10);
		runner.runGames(15);

		SimulationStats stats1 = runner.getTeam1Stats();
		SimulationStats stats2 = runner.getTeam2Stats();

		TestUtils.checkInt("Total Games", runner.getTotalGames(), 25);
		TestUtils.checkInt("Team 1 Wins", stats1.getWins(), 0);
		TestUtils.checkInt("Team 2 Wins", stats2.getWins(), 25);
		TestUtils.checkInt("Ties", runner.getTieGames(), 0);
		TestUtils.checkLong("Team 1 total points", stats1.getTotalPoints(), 5000L);
		TestUtils.checkLong("Team 2 total points", stats2.getTotalPoints(), 7500L);
		TestUtils.checkDouble("Team 1 PPG", stats1.getPPG(), 200.0);
		TestUtils.checkDouble("Team 2 PPG", stats2.getPPG(), 300.0);
		TestUtils.checkDouble("Team 1 standard deviation", stats1.getStandardDeviation(), 0.0);
		TestUtils.checkDouble("Team 2 standard deviation", stats2.getStandardDeviation(), 0.0); 

	}
}