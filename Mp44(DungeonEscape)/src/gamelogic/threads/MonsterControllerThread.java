package gamelogic.threads;

import gamelogic.GameDashBoard;
import gamelogic.combatBegins.PlayerControllerTreasureFound;

public class MonsterControllerThread extends Thread {
    int damage=0;
    int monsterHealth;
    private int playerHealth=50;
    
    public int getPlayerHealth()
    {
        return playerHealth;
    }

    public void run()
    {
        PlayerControllerTreasureFound playerController=new PlayerControllerTreasureFound(null);
        monsterHealth=playerController.getMonsterHealth();
        while(playerController.getMonsterHealth()!=0)
        {
       
        
        if(monsterHealth==40)
        {
            damage=12;
            playerHealth=playerHealth-damage;
        }else if(monsterHealth<=20)
        {
            damage=8;
            playerHealth=playerHealth-damage;
        }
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
           e.printStackTrace();
        }
       
        
    }
    System.out.println("---------------");
    System.out.println("Monster died ");
    System.out.println("Player survived");
    System.out.println("---------------");
    

    }
    

}
