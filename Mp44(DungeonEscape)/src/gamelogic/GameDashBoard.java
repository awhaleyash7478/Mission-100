package gamelogic;

import java.util.Scanner;

public class GameDashBoard {
    Scanner sc;
    public GameDashBoard(Scanner sc)
    {
        this.sc=sc;
    }

    public void gameDashboard()
    {
        int choice=0;
         while(true)
         {
        System.out.println("\n========================================");
        System.out.println("           DUNGEON ESCAPE");
        System.out.println("========================================");
       
         System.out.println("1. START ADVENTURE\n2.HOW TO PLAY\n3.Continue Gameplay\n4.Exit");
        
             System.out.print("\nEnter your choice: ");
         try {
        
            choice=sc.nextInt();
            sc.nextLine();
         } catch (Exception e) {
            System.out.println("\nPls enter the valid choice");
            sc.nextLine();
            continue;
         }
         switch (choice) {
            case 1:
                new CharacterInfo(sc).charInfo();

                
                break;
            case 2:
                     new PlayGuide().viewGuide();
                break;

            case 3:
                //will work on it
                break;
                
         
            default:
                System.out.println("Pls enter the valid  choice");
                continue;
         }
        }
    }

}
