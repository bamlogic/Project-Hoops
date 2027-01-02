public class GameTest {

	public static void testGame(Team team1, Team team2, int possessions,
								int expectedScore1, int expectedScore2) {
		Game gametest = new Game(team1, team2, possessions);

		gametest.simulateGame();

		checkPossesions(team1, possessions);
		checkPossesions(team2, possessions);

		if (team1.getScore() == expectedScore1 && 
			team2.getScore() == expectedScore2) {
			System.out.println("PASS");
		} else {
			System.out.println("FAIL");
			System.out.println("Expected: " + expectedScore1 + " - " + expectedScore2);
			System.out.println("Actual: " + team1.getScore() + " - " + team2.getScore());
			System.out.println();
		}
	}

	private static void checkPossesions(Team team, int expectedPossesions) {
		int possessions = team.getFieldGoalsAttempted() + team.getTurnovers() + team.getMissedShotFoulTrips() - team.getOffensiveRebounds();
		if (possessions != expectedPossesions) {
			System.out.println("FAIL");
			System.out.println("Expected Possessions: " + expectedPossesions);
			System.out.println("Actual Possessions: " + possessions);
		} else {
			System.out.println("PASS");
		}
	}


	
	public static void main(String[] args) {

		Team perfectTwos = new Team("Perfect Twos", 1.0, 0.0, 0.0, 0.0, 0.0);
		Team perfectThrees = new Team("Perfect Threes", 0.0, 1.0, 1.0, 0.0, 0.0);
		Team alwaysMiss = new Team("Rudy Gobert", 0.0, 0.0, 0.5, 0.0, 0.0);
		Team alwaysTurnover = new Team("Always Turnover", 1.0, 1.0, 0.5, 1.0, 0.0);
		Team reboundTest = new Team("Rebound Test", 0.0, 0.0, 0.5, 0.0, 0.50);
		Team guaranteedRebounds = new Team("Guaranteed Rebounds", 0.50, 0.0, 0.0, 0.0, 1.0);
		Team alwaysFouled = new Team("Always Fouled", 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, 1.0, 0.0);
		Team alwaysAndOne = new Team("Always And One", 1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 1.0, 0.0);

		testGame(perfectTwos, perfectThrees, 100, 200, 300);
		testGame(alwaysMiss, perfectTwos, 75, 0, 150);
		testGame(perfectTwos, perfectThrees, 0, 0, 0);
		testGame(perfectThrees, alwaysMiss, 50, 150, 0);
		testGame(perfectTwos, perfectThrees, 1, 2, 3);
		testGame(alwaysTurnover, perfectThrees, 100, 0, 300);
		testGame(reboundTest, perfectTwos, 100, 0, 200);
		testGame(guaranteedRebounds, perfectThrees, 100, 200, 300);
		testGame(alwaysFouled, perfectTwos, 100, 200, 200);
		testGame(alwaysAndOne, perfectThrees, 100, 300, 300);

		TestUtils.checkInt("FGA", alwaysFouled.getFieldGoalsAttempted(), 0);
		TestUtils.checkInt("FTA", alwaysFouled.getFreeThrowsAttempted(), 200);
		TestUtils.checkInt("FTM", alwaysFouled.getFreeThrowsMade(), 200);
		TestUtils.checkInt("Missed Shot Foul Trips", alwaysFouled.getMissedShotFoulTrips(), 100);

		TestUtils.checkInt("FGA", alwaysAndOne.getFieldGoalsAttempted(), 100);
		TestUtils.checkInt("FGM", alwaysAndOne.getFieldGoalsMade(), 100);
		TestUtils.checkInt("FTA", alwaysAndOne.getFreeThrowsAttempted(), 100);
		TestUtils.checkInt("FTM", alwaysAndOne.getFreeThrowsMade(), 100);
		TestUtils.checkInt("Missed Shot Foul Trips", alwaysAndOne.getMissedShotFoulTrips(), 0);
	
		try { 
			Team infiniteRebounds = new Team(
				"Infinite Rebounds", 0.0, 0.0, 0.5, 0.0, 1.0);

			System.out.println("FAIL - Invalid team accepted");

		} catch (IllegalArgumentException e ) {
			System.out.println("PASS - Invalid team rejected");
		}

		try { 
			Team infiniteAndOnes = new Team(
				"Infinite Rebounds", 1.0, 0.0, 0.0, 0.0, 1.0, 0.0, 1.0, 0.0);

			System.out.println("FAIL - Infinte and-ones accepted");

		} catch (IllegalArgumentException e ) {
			System.out.println("PASS - Infinite and-ones rejected");
		}

		try { 
			Team freeThrowsOnly = new Team(
				"Infinite FTS", 0.0, 0.0, 0.0, 0.0, 1.0, 1.0, 1.0, 0.0);

			System.out.println("PASS - Free throw accepted");

		} catch (IllegalArgumentException e ) {
			System.out.println("FAIL - Freethrow team rejected");
		}
	}
}