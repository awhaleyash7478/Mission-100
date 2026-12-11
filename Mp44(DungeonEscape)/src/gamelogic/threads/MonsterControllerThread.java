package gamelogic.threads;

import java.util.Scanner;

import app.Main;
import gamelogic.GameDashBoard;
import gamelogic.combatBegins.PlayerControllerTreasureFound;

public class MonsterControllerThread extends Thread {
    int damage=0;
    int monsterHealth;
    private int playerHealth=50;
  //  PlayerControllerTreasureFound playerController;
  
   
    
    public int getPlayerHealth()
    {
        return playerHealth;
    }

    public void run()
    {
        
        
        
        System.out.println("monster chi health: "+monsterHealth);
        while(true)
        {
          
        
        
            damage=8;
            playerHealth=playerHealth-damage;
      
              if(playerHealth<=0)
        {
            System.out.println("==================================");
           System.out.println("☠ YOUR JOURNEY ENDS HERE... ☠");
System.out.println();
System.out.println("The dungeon claims another soul.\nYou never made it out alive.");
 System.out.println("==================================");

 

 return ;
        }
         System.out.println("\n==================================");
      System.out.println("Goblin attacks!");
System.out.println();
System.out.println("Damage received   : "+damage);
System.out.println();
System.out.println("Player HP           : "+playerHealth);
 System.out.println("\n==================================");
System.out.println();
        try {
            Thread.sleep(2000);
        } catch (Exception e) {
          return ;
        }
       
        
    }
    // System.out.println("---------------");
    // System.out.println("Monster died ");
    // System.out.println("Player survived");
    // System.out.println("---------------");
    

    }
    

}
