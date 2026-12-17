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
		System.out.println("Expected:Player: zbken, Score: 265\n" +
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
	
	//Checks that username can't have a space
	@Test
	public void pub04SetUsername() {
		System.out.println("\npub04SetUsername Test:");
		Player player = new Player("Bob", 10);
		try {
			player.setUsername("B ob");
		} catch (UnsupportedOperationException e){
			System.out.println("Invalid name caught!");
		}
		
	}
	//Checks that username can't have a \
	@Test
	public void pub05SetUsername() {
		System.out.println("\npub04SetUsername Test:");
		Player player = new Player("Bob", 10);
		try {
			player.setUsername("Bo\\tb");
		} catch (UnsupportedOperationException e){
			System.out.println("Invalid name caught!");
		}
	}
	//
	@Test
	public void pub06FruitRandomization() {
		System.out.println("\npub06FruitRandomization Test:");
		
	}
}
