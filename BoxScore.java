/**
 * Individual game statistics
 */
public class BoxScore {

	private int twoPointsMade;
	private int threePointsMade;
	private int twoPointsAttempted;
	private int threePointsAttempted;
	private int turnoversCommitted;
	private int offensiveRebounds;

	//getters
	public int getTwoPointsMade() {
		return twoPointsMade;
	}

	public int getTwoPointsAttempted() {
		return twoPointsAttempted;
	}

	public int getThreePointsMade() {
		return threePointsMade;
	}
	
	public int getThreePointsAttempted() {
		return threePointsAttempted;
	}

	public int getTurnovers() {
		return turnoversCommitted;
	}

	public int getOffensiveRebounds() {
		return offensiveRebounds;
	}

		//derived getters


	public int getFieldGoalsMade() {
		return twoPointsMade + threePointsMade;
	}

	public int getFieldGoalsAttempted() {
		return twoPointsAttempted + threePointsAttempted;
	}

	public int getTotalPoints() {
		return (twoPointsMade * 2)  + (threePointsMade * 3);
	}

	public double getFieldGoalPercentage() {
		if (getFieldGoalsAttempted() == 0) {
			return 0.0;
		}
		return ((double) getFieldGoalsMade() / getFieldGoalsAttempted()) * 100; 
	}

	public double getTwoPointPercentage() {
		if(getTwoPointsAttempted() == 0) {
			return 0.0;
		}
		return ((double) getTwoPointsMade() / getTwoPointsAttempted()) * 100;
	}

	public double getThreePointPercentage() {
		if(getThreePointsAttempted() == 0) {
			return 0.0;
		}
		return ((double) getThreePointsMade() / getThreePointsAttempted()) * 100;
	}

	//recorder

	public void recordTurnover() {
		turnoversCommitted++;
	}

	public void recordTwoPointAttempt(boolean made) {
   		twoPointsAttempted++;

    	if (made) {
       	 twoPointsMade++;
   		 }
	}

	public void recordThreePointAttempt(boolean made) {
		threePointsAttempted++;
		
		if(made) {
			threePointsMade++;
		}	
	}

	public void recordOffensiveRebound() {
		offensiveRebounds++;
	}
	
}