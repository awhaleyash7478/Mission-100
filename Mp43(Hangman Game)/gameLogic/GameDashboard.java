package gameLogic;

import java.util.Scanner;

public class GameDashboard {
    Scanner sc;

    public  GameDashboard(Scanner sc)
    {
        this.sc=sc;

    }


    public void dashBoard()
    {
        int ch;
        while(true)
        {
        System.out.println("-----Hangman Game-----");
        System.out.println("1.Start          2.Exit");
    try {
        ch=sc.nextInt();
         sc.nextLine();

    } catch (Exception e) {
       System.out.println("Pls enter the valid  option");
      sc.nextLine();
       continue;
    }
    if(ch==1)
    {
        StartGame startGame=new StartGame(sc);
       startGame.displayWord();
    }else if(ch==2)
    {
        return ;
    }else 
    {
        System.out.println("Pls enter the valid option");
        sc.nextLine();
        continue;
    }
}
    }


}
