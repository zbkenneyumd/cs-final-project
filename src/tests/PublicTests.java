package tests;

import snakeGame.*;
import java.util.ArrayList;
import org.junit.Test;
import org.junit.FixMethodOrder;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)

//These tests do not make any permanent changes
public class PublicTests {
	
	//Testing if a player can be loaded correctly
	@Test
	public void pub01GetPlayer() {
		ArrayList<Player> players = ScoreManager.loadPlayers();
		System.out.println("\npub01GetPlayerList Test: ");
		System.out.println("Expected:Player: John, Score: 700\n" +
							"Actual:  " + players.get(0));
	}
	//Testing full score list printing
	@Test
	public void pub02LoadPlayers() {
		System.out.println("\npub02LoadPlayers Test:");
		System.out.println(ScoreManager.playersToString());
	}
	
	//Testing printing only top 3 players
	@Test
	public void pub03PrintingTopPlayers() {
		System.out.println("\npub03PrintingTopPlayers Test:");
		System.out.println(ScoreManager.playersToString(3));
	}
	
	
}
