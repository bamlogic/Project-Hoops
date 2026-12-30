public class Game {

// instance variables
	private Team team1;
	private Team team2;
	private int possessionsPerTeam;

// constructor
	public Game(Team team1, Team team2, int possessionsPerTeam) {
	this.team1 = team1;
	this.team2 = team2;
	this.possessionsPerTeam = possessionsPerTeam;
	}

// getter
	public Team getTeam1() {
		return team1;
	}
	public Team getTeam2() {
		return team2;
	}

	private void simulatePossession(Team offense) {
		
		double turnoverRoll = Math.random();

		if (turnoverRoll < offense.getTurnoverProbability()) {
			offense.recordTurnover();
			return;
		}


		boolean offensiveRebound;

		do {

		double shotSelection = Math.random();
		double shotRoll = Math.random();

		boolean made;

			if (shotSelection < offense.getThreePointTendency()) {
   		 	made = shotRoll < offense.getThreePointPercentage();
    		offense.recordThreePointAttempt(made);
			} else {
			made = shotRoll < offense.getTwoPointPercentage();
    		offense.recordTwoPointAttempt(made);
			}

	
		offensiveRebound = !made && Math.random() < offense.getOrebProbability();

		if (offensiveRebound) {
		offense.recordOffensiveRebound();
		}

		} while (offensiveRebound);
	}
		

	public void simulateGame() {
		team1.resetGameStats();
		team2.resetGameStats();
		for (int i = 0; i < possessionsPerTeam; i++) {
			simulatePossession(team1);
			simulatePossession(team2);
		}
	}
	
	public Team determineWinner() {
		if (team1.getScore() > team2.getScore()) {
			return team1;
		} else if (team1.getScore() < team2.getScore()) {
			return team2;
		} else {
			return null;
		}

	}	

}