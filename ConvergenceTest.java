/**
 * Evaluates the statistical convergence of the basketball simulation.
 * Runs a continuous Monte Carlo simulation and compares simulated
 * scoring averages against theoretical expected values at increasing
 * sample sizes to demonstrate the Law of Large Numbers.
 */
public class ConvergenceTest {

	public static void main(String[]args) {

		String headerFormat = "%-12s %12s %12s %14s %14s%n";
		String rowFormat = "%-,12d %12.4f %12.4f %14.4f %14.4f%n";

		int[] checkpoints = {100, 1000, 10000, 100000, 1000000};
		int possessionsPerTeam = 100;

		Team heat = TeamFactory.createHeat();
		Team celtics = TeamFactory.createCeltics();

		Game game = new Game(heat, celtics, possessionsPerTeam);

		SimulationRunner runner = new SimulationRunner(game);

		double team1ExpectedPPG = ExpectedValue.calculateExpectedPoints(heat, possessionsPerTeam);
		double team2ExpectedPPG = ExpectedValue.calculateExpectedPoints(celtics, possessionsPerTeam);


		System.out.printf(headerFormat, "Games", "Heat PPG", "Heat Error", "Celtics PPG", "Celtics Error");
		for (int checkpoint : checkpoints) {
			int additionalGames = checkpoint - runner.getTotalGames();

			runner.runGames(additionalGames);

			double team1PPG = runner.getTeam1Stats().getPPG();
			double team2PPG = runner.getTeam2Stats().getPPG();

			double team1Error = Math.abs(team1PPG - team1ExpectedPPG);
			double team2Error = Math.abs(team2PPG - team2ExpectedPPG);
				
			System.out.printf(rowFormat, runner.getTotalGames(), team1PPG, team1Error, team2PPG, team2Error);
			
			}
		}
	}
