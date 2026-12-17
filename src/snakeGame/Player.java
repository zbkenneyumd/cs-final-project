package snakeGame;

public class Player implements Comparable<Player> {
	private int score;
	private String username;
	
	public Player(String username, int score) {
		this.username = username;
		this.score = score;
	}
	
	public int getScore() {
		return score;
	}
	public String getUsername() {
		return username;
	}
	public void setScore(int score) {
		this.score = score;
	}
	//No unnecessarily long usernames allowed
	public void setUsername(String username) {
		if (username != "" && username.length() < 13 &&
				!username.contains(" ") && !username.contains("\\")) {
			this.username = username;
		} else {
			throw new UnsupportedOperationException(
					"Username must be between 1 and 12 characters"
					+ " with no whitespace or \\!");
		}
	}
	
	//Compare score then username, descending
	public int compareTo(Player other) {
		if (other != null) {
			if (score != other.score) {
				return -1 * (score - other.score);
			}
		}
		return username.compareTo(other.username);
	}
	
	public String toString() {
		return "Player: " + username + ", Score: " + score;
	}
}
