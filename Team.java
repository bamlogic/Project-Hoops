public class Team {

	private String teamName;
	private BoxScore boxScore;
	private double threePointTendency;
	private double twoPointPercentage;
	private double threePointPercentage;
	private double turnoverProbability;
	private double orebProbability;


	public Team(String teamName, double twoPointPercentage, 
				double threePointPercentage, double threePointTendency, double turnoverProbability, double orebProbability) {
		this.teamName = teamName;
		this.boxScore = new BoxScore();
		this.twoPointPercentage = twoPointPercentage;
		this.threePointPercentage = threePointPercentage;
		this.threePointTendency = threePointTendency;
		this.turnoverProbability = turnoverProbability;
		this.orebProbability = orebProbability;

		boolean canMakeTwo = twoPointPercentage > 0 && threePointTendency < 1.0;
		boolean canMakeThree = threePointPercentage > 0 && threePointTendency > 0;

		if (!canMakeTwo && !canMakeThree && orebProbability >= 1.0 && turnoverProbability < 1.0) {
			throw new IllegalArgumentException(
				"Invalid team configuration: infinite possession possible");
		}


	}

	// getters
	public String getTeamName() {
		return teamName;
	}

	public int getScore() {
		return boxScore.getTotalPoints();
	}

	public int getTwoPointsMade(){
		return boxScore.getTwoPointsMade();
	}

	public int getTwoPointsAttempted() {
		return boxScore.getTwoPointsAttempted();
	}

	public double getTwoPointPercentage() {
		return twoPointPercentage;
	}

	public int getThreePointsMade() {
		return boxScore.getThreePointsMade();
	}

	public int getThreePointsAttempted() {
		return boxScore.getThreePointsAttempted();
	}

	public double getThreePointPercentage() {
		return threePointPercentage;
	}

	public double getThreePointTendency(){
		return threePointTendency;
	}

	public int getFieldGoalsMade() {
		return boxScore.getFieldGoalsMade();
	}

	public int getFieldGoalsAttempted() {
		return boxScore.getFieldGoalsAttempted();
	}

	public double getGameFieldGoalPercentage() {
		return boxScore.getFieldGoalPercentage();
	}

	public double getGameTwoPointPercentage() {
		return boxScore.getTwoPointPercentage();
	}

	public double getGameThreePointPercentage() {
		return boxScore.getThreePointPercentage();
	}

	public double getTurnoverProbability() {
		return turnoverProbability;
	}

	public int getTurnovers() {
		return boxScore.getTurnovers();
	}

	public double getOrebProbability() {
		return orebProbability;
	}

	public int getOffensiveRebounds () {
		return boxScore.getOffensiveRebounds();
	}



	// updaters

	public void resetGameStats() {
		boxScore = new BoxScore();
	}

	public void recordTwoPointAttempt(boolean made) {
		boxScore.recordTwoPointAttempt(made);
	}

	public void recordThreePointAttempt(boolean made) {
		boxScore.recordThreePointAttempt(made);
	}

	public void recordTurnover() {
		boxScore.recordTurnover();
	}

	public void recordOffensiveRebound() {
		boxScore.recordOffensiveRebound();
	}
} 