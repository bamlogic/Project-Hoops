public class BoxScorePrinter {

	private static void printRow(String stat, String value1, String value2) {
		System.out.printf("%-15s %14s %16s%n", stat, value1, value2);
	}

	public static void printBoxScore(Game game) {

		Team winner = game.determineWinner();
		Team team1 = game.getTeam1();
		Team team2 = game.getTeam2();
		int margin = Math.abs(team1.getScore() - team2.getScore());

		System.out.println("================ FINAL BOX SCORE ================");
		System.out.println();

		printRow("Stat", team1.getTeamName(), team2.getTeamName());
		System.out.println("-------------------------------------------------");

		printRow("PTS", String.valueOf(team1.getScore()), String.valueOf(team2.getScore()));
		printRow("FG", team1.getFieldGoalsMade() + "/" + team1.getFieldGoalsAttempted(),
					team2.getFieldGoalsMade() + "/" + team2.getFieldGoalsAttempted());
		printRow("FG%", 
					String.format("%.1f%%", team1.getGameFieldGoalPercentage()),
					String.format("%.1f%%", team2.getGameFieldGoalPercentage()));
		printRow("2PT", team1.getTwoPointsMade() + "/" + team1.getTwoPointsAttempted(),
					team2.getTwoPointsMade() + "/" + team2.getTwoPointsAttempted());
		printRow("2PT%", 
					String.format("%.1f%%", team1.getGameTwoPointPercentage()),
					String.format("%.1f%%", team2.getGameTwoPointPercentage()));
		printRow("3PT", team1.getThreePointsMade() + "/" + team1.getThreePointsAttempted(),
					team2.getThreePointsMade() + "/" + team2.getThreePointsAttempted());
		printRow("3PT%", 
					String.format("%.1f%%", team1.getGameThreePointPercentage()),
					String.format("%.1f%%", team2.getGameThreePointPercentage()));
		printRow("FT", team1.getFreeThrowsMade() + "/" + team1.getFreeThrowsAttempted(),
					team2.getFreeThrowsMade() + "/" + team2.getFreeThrowsAttempted());
		printRow("FT%", 
					String.format("%.1f%%", team1.getGameFreeThrowPercentage()),
					String.format("%.1f%%", team2.getGameFreeThrowPercentage()));
		printRow("TOV", String.valueOf(team1.getTurnovers()), String.valueOf(team2.getTurnovers()));
		printRow("OREB", String.valueOf(team1.getOffensiveRebounds()), String.valueOf(team2.getOffensiveRebounds()));
		System.out.println("-------------------------------------------------");
		if(winner == null) {
			System.out.println("Tie Game");
		} else {
			System.out.println("Winner: " + winner.getTeamName());
			System.out.println("Margin of Victory: " + margin );
		}
		System.out.println("=================================================");

	}
}