package tests;


import org.junit.Test;
import org.junit.FixMethodOrder;
import org.junit.runners.MethodSorters;

import snakeGame.*;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)

/*Release tests may modify the scores.txt file, so these are kept separate
 *They are not supposed to permanently modify the file, any action that is done
 *Should be undone within the same or very next test
 */
public class ReleaseTests {
	
	//Testing full score list printing
	@Test
	public void rel01AddPlayer() {
		System.out.println("\nrel01AddPlayer Test: ");
		System.out.println("Current list:");
		System.out.println(ScoreManager.playersToString());
		Player wayne = new Player("Wayne", 1100);
		System.out.println("Adding: " + wayne);
		ScoreManager.addPlayer(wayne);
		System.out.println("New list:");
		System.out.println(ScoreManager.playersToString());
	}
	//I thought there would be more but I ended up not using any other methods
	//that modify the txt file...
	
}
