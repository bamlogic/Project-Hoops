/**
 * Simulates repeated basketball games between two teams to estimate
 * win probabilities, average scoring, and point differential.
 * Compares simulated scoring averages against theoretical expected
 * values to measure prediction error.
 */
public class MonteCarlo {


	public static void main(String[] args) {

		//Simulation settings
		int gamesSimulated = 10000;
		int possessionsPerTeam = 100;

		//Team initialization
		Team heat = TeamFactory.createHeat();
		Team celtics = TeamFactory.createCeltics();

		Game game = new Game(heat, celtics, possessionsPerTeam);
		SimulationRunner runner = new SimulationRunner(game);

		//Theoretical predictions
		double team1ExpectedPPG = ExpectedValue.calculateExpectedPoints(heat, possessionsPerTeam);
		double team2ExpectedPPG = ExpectedValue.calculateExpectedPoints(celtics, possessionsPerTeam);

		//Run Simulation
		runner.runGames(gamesSimulated);

		//Retrieve results
		SimulationStats heatStats = runner.getTeam1Stats();
		SimulationStats celticsStats = runner.getTeam2Stats();
		int tieGames = runner.getTieGames();
		
		
		//Calculate Statistics
		double team1PPG = heatStats.getPPG();
		double team2PPG = celticsStats.getPPG();
		
		double pointDifferential = team1PPG - team2PPG;


		double team1Error = team1PPG - team1ExpectedPPG;
		double team2Error = team2PPG - team2ExpectedPPG;

		//Print Statistics
		String header = String.format(
    		"%-10s %7s %8s %8s %9s %8s %9s %8s",
    		"Team", "Wins", "Win%", "PPG", "Exp. PPG",
    		"Error", "Variance", "Std Dev");
		String rowFormat = "%-10s %,7d %7.2f%% %8.2f %9.2f %+8.2f %9.2f %8.2f%n";
		String divider = "-".repeat(header.length());
		String border = "=".repeat(header.length());

		System.out.println(border);
		System.out.println("MONTE CARLO SIMULATION");
		System.out.println(border);

		System.out.printf("%nGames Simulated: %,d%n%n", gamesSimulated);
		System.out.printf("Possessions Per Team: %d%n%n", possessionsPerTeam);

		System.out.println(header);
		System.out.println(divider);

		System.out.printf(rowFormat,
    		heat.getTeamName(), heatStats.getWins(),
    		heatStats.getWinPercentage(), team1PPG,
    		team1ExpectedPPG, team1Error,
    		heatStats.getVariance(), heatStats.getStandardDeviation());

		System.out.printf(rowFormat,
    		celtics.getTeamName(), celticsStats.getWins(),
    		celticsStats.getWinPercentage(), team2PPG,
    		team2ExpectedPPG, team2Error,
    		celticsStats.getVariance(), celticsStats.getStandardDeviation());

		System.out.println(divider);
		System.out.printf("Tie Games: %,d%n", tieGames);
		System.out.printf("Point Differential: %+.2f%n", pointDifferential);
		System.out.println(border);


	}
}