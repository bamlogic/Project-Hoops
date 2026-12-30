public class MonteCarlo {


	public static void main(String[] args) {

		//Simulation settings
		int gamesSimulated = 10000;
		int possessionsPerTeam = 100;

		//Counters
		int team1Wins = 0;
		int team2Wins = 0;
		int tieGames = 0;
		int team1Points = 0;
		int team2Points = 0;

		Team heat = TeamFactory.createHeat();
		Team celtics = TeamFactory.createCeltics();
		Game monteCarGame = new Game(heat, celtics, possessionsPerTeam);

		double team1ExpectedPPG = ExpectedValue.calculateExpectedPoints(heat, possessionsPerTeam);
		double team2ExpectedPPG = ExpectedValue.calculateExpectedPoints(celtics, possessionsPerTeam);
		//Simulation Loop
		for (int i = 0; i < gamesSimulated; i++) {
			monteCarGame.simulateGame();
			team1Points += heat.getScore();
			team2Points += celtics.getScore();

			Team winner = monteCarGame.determineWinner();
			if (winner == null) {
				tieGames++;
			} else if (winner == heat){
				team1Wins++;
			} else {
				team2Wins++;
			}
		}
		
		/*Games Simulated Check
		System.out.println(team1Wins + team2Wins + tieGames);*/

		//Calculate Statistics
		double team1PPG = (double) team1Points / gamesSimulated;
		double team2PPG = (double) team2Points / gamesSimulated;
		double team1WinPercentage = ( (double) team1Wins / gamesSimulated) * 100;
		double team2WinPercentage = ( (double) team2Wins / gamesSimulated) * 100;
		double pointDifferential = team1PPG - team2PPG;

		double team1Error = team1PPG - team1ExpectedPPG;
		double team2Error = team2PPG - team2ExpectedPPG;

		//Print Statistics
		System.out.println("========== MONTE CARLO SIMULATION ==========");
		System.out.printf("%nGames Simulated: %,d%n%n", gamesSimulated);
		System.out.printf("%-12s %8s %9s %8s %12s %8s%n",
  		  "Team", "Wins", "Win%", "PPG", "Expected PPG", "Error");
		String rowFormat = "%-12s %8d %8.2f%% %8.2f %12.2f %+8.2f%n";

		System.out.printf(rowFormat,
    	heat.getTeamName(), team1Wins,
   		team1WinPercentage, team1PPG,
    	team1ExpectedPPG, team1Error);

		System.out.printf(rowFormat,
    	celtics.getTeamName(), team2Wins,
    	team2WinPercentage, team2PPG,
    	team2ExpectedPPG, team2Error);


	}
}