package gameLogic;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

public class CalculateMoves {
    public int  calculateMoves(int userVal,int comVal)
    {
        HashMap<Integer, Integer> ladder = new HashMap<>();

        ladder.put(4, 25);
        ladder.put(13, 46);
        ladder.put(33, 49);
        ladder.put(42, 63);
        ladder.put(50, 69);
        ladder.put(62, 81);
        ladder.put(74, 92);


        HashMap<Integer, Integer> snake = new HashMap<>();

        snake.put(27, 5);
        snake.put(40, 3);
        snake.put(43, 18);
        snake.put(54, 31);
        snake.put(66, 45);
        snake.put(89, 53);
        snake.put(99, 41);
int key=0;
        int value = key;
        if(ladder.containsKey(userVal))
       {
           value =ladder.get(userVal);

       }else if(ladder.containsKey(comVal))
       {
           value =ladder.get(comVal);
       }else if(snake.containsKey(userVal))
       {
           value =snake.get(userVal);
       }else if(snake.containsKey(comVal))
       {
           value =snake.get(comVal);
       }


    return value;







    }
}
