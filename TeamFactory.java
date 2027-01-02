public class TeamFactory {

	//Team(name, 2PT%, 3PT%, 3PT Tendency, Turnover%, OREB%, FT%
	//,2PT Foul Prob, 3PT Foul Prob)
	public static Team createHeat() {
		return new Team("Heat", 0.55, 0.36, 0.40, 0.10, 0.12, 0.80, 0.10, 0.02);
	}

	public static Team createCeltics() {
		return new Team("Celtics", 0.57, 0.39, 0.48, 0.12, 0.28, 0.82, 0.08, 0.02);
	}
}