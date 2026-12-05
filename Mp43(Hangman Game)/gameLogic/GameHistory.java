package gameLogic;
import java.util.ArrayList;
import java.util.Collections;
public class GameHistory {
    public void viewHistory(int count,ArrayList <Integer>storedTime)
    {
        int bestTime=Collections.min(storedTime);
        int worstTime=Collections.max(storedTime);
        System.out.println("\n--------HangMan---------");
        System.out.println("Total Attempted Words: "+count);

        System.out.println("Best time: "+bestTime);
        System.out.println("Worst time: "+worstTime);

        System.out.println("\n-------Enjoy..!---------");
        return ;
    }

}
