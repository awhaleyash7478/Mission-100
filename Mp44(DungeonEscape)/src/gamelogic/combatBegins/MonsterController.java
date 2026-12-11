package gamelogic.combatBegins;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Properties;
import java.util.Scanner;

import gamelogic.threads.MonsterControllerThread;
import gamelogic.threads.WaitingTimerThread;

public class MonsterController {
    Scanner sc;
    public MonsterController(Scanner sc)
    {
        this.sc=sc;
        
    }
    // MonsterControllerThread monsterControllerThread=new MonsterControllerThread();
   
int monsterHealth=0;

    public void monsterDetails() {
        int level=0, maxHealth=0,    defense=0;
              String attack=null;
          String enemy=null;
   
             
            
                       

        try {
            Properties properties = new Properties();
            FileReader fileReader = new FileReader("Mission-100\\Mp44(DungeonEscape)\\src\\gameData\\monsterInfo.txt");
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            properties.load(bufferedReader);
           enemy= properties.getProperty("Enemy");
            monsterHealth=Integer.parseInt(properties.getProperty("Health"));
            attack=properties.getProperty("Attack");
            defense=Integer.parseInt(properties.getProperty("Defense"));
            level =Integer.parseInt(properties.getProperty("Level"));

       
            


        } catch (Exception e) {
        e.printStackTrace();
        }
                     System.out.println("========================================");
        System.out.println("          ENEMY ENCOUNTER");
        System.out.println("========================================");
        System.out.println("Enemy       : "+enemy);
        System.out.println("Level       : "+level);
        System.out.println("Health      : "+monsterHealth);
        System.out.println("Attack      : "+attack);
        System.out.println("Defense     : "+defense);
        System.out.println("\n========================================");
       WaitingTimerThread waitingTimerThread=new WaitingTimerThread();



waitingTimerThread.start();
try 
{


waitingTimerThread.join();
}catch(Exception e)
{
    e.printStackTrace();
}    

        monsterAttack();
      
        


    }
    public void monsterAttack()
    {
         MonsterControllerThread monsterControllerThread=new MonsterControllerThread();
  monsterControllerThread.setDaemon(true);
 monsterControllerThread.start();
    
       new AttackRateController(monsterControllerThread).decideAttackRate();
       




        
    
    }

    

}
