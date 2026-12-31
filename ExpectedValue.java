public class ExpectedValue {

	

	public static double calculateMakeProbability(Team team) {
		double threePointTendency = team.getThreePointTendency();
		double twoPointTendency = 1.0 - threePointTendency;

		double fgPercent = (twoPointTendency * team.getTwoPointPercentage()) 
			+ (threePointTendency * team.getThreePointPercentage());

			return fgPercent;
	}

	public static double calculateReboundProbability(Team team) {
		double reboundProb = (1 - calculateMakeProbability(team)) 
		* team.getOrebProbability();
		return reboundProb;
	}

	public static double calculateExpectedFGA(Team team, int possessions) {
		double initialAttempts = possessions * (1 - team.getTurnoverProbability()); 
		double reboundProbability = calculateReboundProbability(team);
		if (initialAttempts == 0) {
			return 0.0;
		}
		return initialAttempts / (1 - reboundProbability);
	}

	public static double calculateExpectedOreb(Team team, int possessions) {
	  	double initialAttempts = possessions * (1 - team.getTurnoverProbability());
	  	double totalAttempts = calculateExpectedFGA(team, possessions);
	  	double expectedOreb = totalAttempts - initialAttempts;
	  	return expectedOreb;
	}

	public static double calculateExpectedPoints(Team team, int possessions) {
		double threePointTendency = team.getThreePointTendency();
		double twoPointTendency = 1.0 - threePointTendency;
		double expectedFGA = calculateExpectedFGA(team, possessions);
		double expectedTwoPointContribution = (twoPointTendency * team.getTwoPointPercentage() * 2);
		double expectedThreePointContribution = (threePointTendency * team.getThreePointPercentage() * 3);
		double expectedPointsPerShot = expectedTwoPointContribution + expectedThreePointContribution;
		
		return (expectedTwoPointContribution + expectedThreePointContribution) * expectedFGA;
	}
}