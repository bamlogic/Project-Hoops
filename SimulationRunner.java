public class SimulationRunner {

	private Game game;
	private SimulationStats team1Stats;
	private SimulationStats team2Stats;

	public SimulationRunner(Game game) {
		this.game = game;
		this.team1Stats = new SimulationStats();
		this.team2Stats = new SimulationStats();
	} 

	//getters
	public Game getGame() {
		return game;
	}

	public SimulationStats getTeam1Stats() {
		return team1Stats;
	}

	public SimulationStats getTeam2Stats() {
		return team2Stats;
	}

	public int getTotalGames() {
		return team1Stats.getGamesPlayed();
	}

	public int getTieGames() {
		return getTotalGames() - (team1Stats.getWins() + team2Stats.getWins());
	}
	//
	public void runGames(int additionalGames) {
		Team team1 = game.getTeam1();
		Team team2 = game.getTeam2();

		for (int i = 0; i < additionalGames; i++) {
			game.simulateGame();

			Team winner = game.determineWinner();

			team1Stats.recordGame(team1.getScore(), winner == team1);
			team2Stats.recordGame(team2.getScore(), winner == team2);
		}
	}

	
}
