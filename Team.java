public class Team {

	private String teamName;
	private BoxScore boxScore;
	private double threePointTendency;
	private double twoPointPercentage;
	private double threePointPercentage;

	public Team(String teamName, double twoPointPercentage, 
				double threePointPercentage, double threePointTendency) {
		this.teamName = teamName;
		this.boxScore = new BoxScore();
		this.twoPointPercentage = twoPointPercentage;
		this.threePointPercentage = threePointPercentage;
		this.threePointTendency = threePointTendency;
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
} 