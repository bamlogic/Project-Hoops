public class TeamFactory {

	//Team(name, 2PT%, 3PT%, 3PT Tendency, Turnover%, OREB%)
	public static Team createHeat() {
		return new Team("Heat", 0.55, 0.36, 0.40, 0.10, 0.12);
	}

	public static Team createCeltics() {
		return new Team("Celtics", 0.57, 0.39, 0.48, 0.12, 0.28);
	}
}