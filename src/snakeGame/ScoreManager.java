package snakeGame;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class ScoreManager {
	
	private static final String PLAYER_FILE = "score-file/scores.txt";
	
	public static ArrayList<Player> loadPlayers() {
		ArrayList<Player> players = new ArrayList<>();
		try {
			Scanner scanner = new Scanner(new File(PLAYER_FILE));
			
			while (scanner.hasNext()) {
				players.add(new Player(scanner.next(), scanner.nextInt()));
			}
			scanner.close();
			
			Collections.sort(players);
			
			return players;
			
		} catch (FileNotFoundException e) {
			System.err.println("File not found");
			return players;
		}
	}
	
	public static void addPlayer(Player player) {
		try (BufferedWriter writer =
				new BufferedWriter(new FileWriter(PLAYER_FILE, true))) {
			writer.write(player.getUsername() + " " + player.getScore() + "\n");
		} catch (IOException e) {
			System.out.println("Buffered Writer failed!");
		}
	}
	
	public static void addPlayer(String username, int score) {
		addPlayer(new Player(username, score));
	}
	
	/*RECURSION!
	 * amount refers to how many of the top players to print (used for leadboard)
	 */
	
	public static String playersToString(int amount) {
		ArrayList<Player> players = loadPlayers();
		
		//Recursive call
		return playersToStringAux(amount, 0, players);
	}
	public static String playersToStringAux(int amount, int index,
											ArrayList<Player> players) {
		//Base case
		if (index >= amount) {
			return "";
		}
		//Recursive call
		return (index + 1) + " " + players.get(index) + "\n" +
				playersToStringAux(amount, index + 1, players);
	}
	
	//prints all players
	public static String playersToString() {
		ArrayList<Player> players = loadPlayers();
		return playersToString(players.size() - 1);
	}
	
	//Finds a player, used for current run leaderboard position
	public static int playerIndex(Player player) {
		String username = player.getUsername();
		int score = player.getScore();
		ArrayList<Player> players = loadPlayers();
		//Iterates through players to find a matching username and score
		for (int i = 0; i < players.size(); i++) {
			if (players.get(i).getUsername().equals(username) &&
					players.get(i).getScore() == score) {
				return i;
			}
		}
		return -1; //-1 if not found
	}
	
}








