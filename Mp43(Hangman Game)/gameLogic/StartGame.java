package gameLogic;

import java.util.HashMap;

public class StartGame {
 GameDatabase gameDatabase=new GameDatabase();
    HashMap <String ,String>selected=new HashMap<>();

    public void hangman()
    {
        String word;
        String hint;
        int lives=3;
        System.out.println("-----HangMan-----\n");
       selected=gameDatabase.getWord();
       word=selected.keySet().iterator().next();
       hint=selected.get(word);

       System.out.println("the word: "+word+"and hint : "+hint);
       int length=word.length();
       System.out.println("the length of word: "+length);
       for(int i=1;i<=length;i++)
       {
        System.out.print("_ ");

       }
       System.out.println("[hint: "+hint+"]");
       System.out.println("lives: "+lives);
       System.out.println("Lives: ");
       for(int i=0;i<lives;i++)
       {
        System.out.print("*");
       }



        
    }

}
