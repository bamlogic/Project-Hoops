public class GameTest {

	public static void testGame(Team team1, Team team2, int possessions,
								int expectedScore1, int expectedScore2) {
		Game gametest = new Game(team1, team2, possessions);

		gametest.simulateGame();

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


	
	public static void main(String[] args) {

		Team perfectTwos = new Team("Perfect Twos", 1.0, 0.0, 0.0, 0.0);
		Team perfectThrees = new Team("Perfect Threes", 0.0, 1.0, 1.0, 0.0);
		Team alwaysMiss = new Team("Rudy Gobert", 0.0, 0.0, 0.5, 0.0);
		Team alwaysTurnover = new Team("Always Turnover", 1.0, 1.0, 0.5, 1.0);

		testGame(perfectTwos, perfectThrees, 100, 200, 300);
		testGame(alwaysMiss, perfectTwos, 75, 0, 150);
		testGame(perfectTwos, perfectThrees, 0, 0, 0);
		testGame(perfectThrees, alwaysMiss, 50, 150, 0);
		testGame(perfectTwos, perfectThrees, 1, 2, 3);
		testGame(alwaysTurnover, perfectThrees, 100, 0, 300);

		if(alwaysTurnover.getTurnovers() +
		 alwaysTurnover.getFieldGoalsAttempted() == 100) {
			System.out.println("PASS");
		} else {
			System.out.println("FAIL");
		}
	}
}