public class Team {

	private String teamName;
	private BoxScore boxScore;
	private double threePointTendency;
	private double twoPointPercentage;
	private double threePointPercentage;
	private double turnoverProbability;
	private double orebProbability;
	private double freeThrowPercentage;
	private double twoPointFoulProbability;
	private double threePointFoulProbability;


	public Team(String teamName, double twoPointPercentage, 
				double threePointPercentage, double threePointTendency,
				 double turnoverProbability, double orebProbability) {

		this(teamName, twoPointPercentage, threePointPercentage, 
			threePointTendency, turnoverProbability, orebProbability,
			0.0, 0.0, 0.0);
	}

	public Team(String teamName, double twoPointPercentage,
            double threePointPercentage, double threePointTendency,
            double turnoverProbability, double orebProbability,
            double freeThrowPercentage, double twoPointFoulProbability,
            double threePointFoulProbability) {
		this.teamName = teamName;
		this.boxScore = new BoxScore();
		this.twoPointPercentage = twoPointPercentage;
		this.threePointPercentage = threePointPercentage;
		this.threePointTendency = threePointTendency;
		this.turnoverProbability = turnoverProbability;
		this.orebProbability = orebProbability;
		this.freeThrowPercentage = freeThrowPercentage;
		this.twoPointFoulProbability = twoPointFoulProbability;
		this.threePointFoulProbability = threePointFoulProbability;

		boolean canUnfouledMakeTwo = twoPointPercentage > 0
			 && threePointTendency < 1.0 && twoPointFoulProbability < 1.0;

		boolean canUnfouledMakeThree = threePointPercentage > 0 
			&& threePointTendency > 0 && threePointFoulProbability < 1.0;

		boolean canDrawTwoPointFoul = threePointTendency < 1.0
 	   		&& twoPointFoulProbability > 0;

		boolean canDrawThreePointFoul = threePointTendency > 0
			&& threePointFoulProbability > 0;

		boolean canMakeFinalFreeThrow = freeThrowPercentage > 0
			&& (canDrawTwoPointFoul || canDrawThreePointFoul);

		if (!canUnfouledMakeTwo && !canUnfouledMakeThree && !canMakeFinalFreeThrow
			&& orebProbability >= 1 && turnoverProbability < 1.0) {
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

	public double getFreeThrowPercentage() {
		return freeThrowPercentage;
	}

	public double getGameFreeThrowPercentage() {
		return boxScore.getFreeThrowPercentage();
	}

	public double getTwoPointFoulProbability() {
		return twoPointFoulProbability;
	}

	public double getThreePointFoulProbability() {
		return threePointFoulProbability;
	}

	public int getFreeThrowsMade() {
		return boxScore.getFreeThrowsMade();
	}

	public int getFreeThrowsAttempted() {
		return boxScore.getFreeThrowsAttempted();
	}

	public int getMissedShotFoulTrips() {
		return boxScore.getMissedShotFoulTrips();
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

	public void recordFreeThrowAttempt(boolean made) {
		boxScore.recordFreeThrowAttempt(made);
	}

	public void recordMissedShotFoulTrip() {
		boxScore.recordMissedShotFoulTrip();
	}
} 