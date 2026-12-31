public class SimulationStats {

	private int gamesPlayed;
	private int wins;
	private long totalPoints;
	private long sumOfSquares;

	public SimulationStats() {
		this.gamesPlayed = 0;
		this.wins = 0;
		this.totalPoints = 0;
		this.sumOfSquares = 0;
	}

	//getters
	public int getGamesPlayed() {
		return gamesPlayed;
	}

	public int getWins() {
		return wins;
	}

	public long getTotalPoints() {
		return totalPoints;
	}

	public long getSumOfSquares() {
		return sumOfSquares;
	}

	//derived getters
	public double getPPG() {
		if (gamesPlayed == 0) {
			return 0.0;
		}
		return (double) totalPoints / gamesPlayed;
	}

	public double getWinPercentage() {
		if (gamesPlayed == 0) {
			return 0.0;
		}
		return (double) wins / gamesPlayed * 100;
	}

	public double getVariance() {
		if (gamesPlayed == 0) {
			return 0.0;
		}

	 double mean = getPPG();
		return (double) sumOfSquares / gamesPlayed - (mean * mean);
	}

	public double getStandardDeviation() {
		return Math.sqrt(getVariance());
	}

	//updaters
	public void recordGame(int points, boolean won) {
		gamesPlayed++;

		if (won) {
			wins++;
		}

		totalPoints += points;
		sumOfSquares += (long) points * points;
	}
}