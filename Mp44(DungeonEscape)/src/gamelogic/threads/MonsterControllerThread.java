package gamelogic.threads;

import gamelogic.GameDashBoard;
import gamelogic.combatBegins.PlayerController;

public class MonsterControllerThread extends Thread {
    int damage=0;
    int monsterHealth;
    private int playerHealth;
    
    public int getPlayerHealth()
    {
        return playerHealth;
    }
    public MonsterControllerThread(int playerHealth)
    {
        this.playerHealth=playerHealth;
    }
    public void run()
    {
        PlayerController playerController=new PlayerController(null);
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
            System.out.println("----------------------------------");
            System.out.println("You died like other's");
            System.out.println("No one ever escape this dungeon");
            System.out.println("-----------------------------------");
      return ;
        }
      System.out.println("Goblin attacks!");
System.out.println();
System.out.println("Damage received   : "+damage);
System.out.println();
System.out.println("Player HP           : "+playerHealth);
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
