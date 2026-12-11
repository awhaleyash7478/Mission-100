package gamelogic.combatBegins;

import java.util.Random;
import java.util.Scanner;

import gamelogic.GameDashBoard;
import gamelogic.threads.MonsterControllerThread;

public class PlayerControllerTreasureFound {
    Scanner sc;
    MonsterControllerThread monsterControllerThread;

    public PlayerControllerTreasureFound(MonsterControllerThread monsterControllerThread)
    {
        this.monsterControllerThread=monsterControllerThread;
          playerHealth=monsterControllerThread.getPlayerHealth();
            
    sc=new Scanner(System.in);
   
  
    
    }
   // MonsterControllerThread monsterThread=new MonsterControllerThread(this);
    private int playerHealth;
 
// public PlayerControllerTreasureFound(
//         Scanner sc,
//         MonsterControllerThread thread) {
           


//     this.sc = sc;
//     this.monsterControllerThread = thread;
//     System.out.println("thread is : "+monsterControllerThread);
//     System.out.println("===================dw hrfq8 g85r ");
//     playerHealth=monsterControllerThread.getPlayerHealth();
//     System.out.println("hey the player health in cons: "+playerHealth);
//     this.playerAttack();
// }
  
   private int monsterHealth=40;

    

   public int  getMonsterHealth()
   {
    return  monsterHealth;
   }
    public void playerAttack()
    {
       
      
         System.out.println("hey the player health in fun: "+playerHealth);
        
        
        int action=0;
        while (true) {
    
        System.out.println("       YOU VS CAVE GOBLIN");
System.out.println();
System.out.println("Player: "+playerHealth+" "+"Goblin: "+monsterHealth);
System.out.println();
System.out.println("--------------------------------");
System.out.println("1. Normal Attack");
System.out.println("2. Heavy Attack");
System.out.println("3. Defend");
System.out.println("4. Use Health Potion");
System.out.println("5. Escape");
System.out.println("--------------------------------");


if(monsterHealth<0)
{
   System.out.println("---------------");
    System.out.println("Monster died ");
    System.out.println("Player survived");
    System.out.println("---------------");
    monsterControllerThread.interrupt();
    new GameDashBoard(sc).gameDashboard();
    return ;
}
System.out.print("Choose your action: ");

try {
    action=sc.nextInt();
} catch (Exception e) {
    System.out.println("Pls enter the valid choice");
    sc.nextLine();
    continue;
}
if(action==1)
{
    normalAttack();


}else if(action==2)
{
    heavyAttack();
}else if(action==3)
{
    defense();
}else if(action==4)
{
    
    useHealthPotion();
}else if(action==5)
{
    escape();
}
else 
{

    System.out.println("Pls enter the valid choice");
    System.out.println("Don't waste time , you will die");
    continue;

}
    }

        
    }
    public void useHealthPotion()
    {
         playerHealth=monsterControllerThread.getPlayerHealth();

        System.out.println("Alex quickly pulls out a Health Potion and drinks it to restore his health!");
System.out.println("Health Restored +10");
System.out.println("Player");
System.out.println("Health  : "+playerHealth);

        
       
    }
    public  void normalAttack()
    {
          playerHealth=monsterControllerThread.getPlayerHealth();
      
      System.out.println("\nPlayer swings his rusty sword at the Cave Goblin!");
        monsterHealth=monsterHealth-13;
        System.out.println("\n================================");
System.out.println("          COMBAT RESULT");
System.out.println("================================");
System.out.println();
System.out.println("Player");
System.out.println("Health : "+playerHealth);
System.out.println();
System.out.println("GOBLIN");
System.out.println("Health : "+monsterHealth);
System.out.println();
System.out.println("--------------------------------");
System.out.println("Alex attacks!");
System.out.println();
System.out.println("Base Damage       : 15");
System.out.println("Goblin Defense    : 2");
System.out.println("Actual Damage     : 13");
System.out.println();
System.out.println("Goblin HP         : "+monsterHealth);
System.out.println();
System.out.println("--------------------------------");

System.out.println("================================");

    }
    public void heavyAttack()
    {
         playerHealth=monsterControllerThread.getPlayerHealth();
        System.out.println("\nPlayer grips the Rusty Sword with both hands and delivers a powerful strike!");
                monsterHealth=monsterHealth-25;
        System.out.println("\n================================");
System.out.println("          COMBAT RESULT");
System.out.println("================================");
System.out.println();
System.out.println("Player");
System.out.println("Health : "+playerHealth);
System.out.println();
System.out.println("GOBLIN");
System.out.println("Health : "+monsterHealth);
System.out.println();
System.out.println("--------------------------------");
System.out.println("Alex attacks!");
System.out.println();
System.out.println("Base Damage       : 27");
System.out.println("Goblin Defense    : 2");
System.out.println("Actual Damage     : 25");
System.out.println();
System.out.println("Goblin HP         : "+monsterHealth);
System.out.println();
System.out.println("--------------------------------");

System.out.println("================================");


    }
    public void defense()
    {
         playerHealth=monsterControllerThread.getPlayerHealth();
        playerHealth=playerHealth-5;
        System.out.println("\nAlex raises his Rusty Sword and takes a defensive stance!");
        System.out.println("\n================================");
System.out.println("          COMBAT RESULT");
System.out.println("================================");
System.out.println();
System.out.println("Player");
System.out.println("Health  : "+playerHealth);

System.out.println();
System.out.println("GOBLIN");
System.out.println("Health  : "+monsterHealth);
System.out.println();
System.out.println("--------------------------------");
System.out.println("Player uses DEFEND!");
System.out.println();
System.out.println("No damage dealt.");
System.out.println();
System.out.println("Defensive stance activated!");
System.out.println("Incoming damage reduced by 50%.");
System.out.println();
System.out.println("--------------------------------");
System.out.println("Goblin attacks!");
System.out.println();
System.out.println("Goblin Damage     : 10");
System.out.println("Damage Blocked    : 5");
System.out.println("Actual Damage     : 5");
System.out.println();
System.out.println("Alex HP           :  "+playerHealth);
System.out.println();
System.out.println("================================");

    }
    public void escape()
    {
        playerHealth=monsterControllerThread.getPlayerHealth();
        System.out.println("\nAlex turns around and tries to escape from the Cave Goblin!");
        Random random=new Random();
        int escape=random.nextInt(10, 100);
        String result=null;
         if(escape>=60)
        {
          result="Success!";
            
        }else 
        {
            result="Failure!";
        }
        System.out.println("================================");
System.out.println("          ESCAPE ATTEMPT");
System.out.println("================================");
System.out.println();
System.out.println("Escape Success Chance : 60%");
System.out.println("Dice Roll             : "+escape);
System.out.println();
System.out.println("Result: "+result);
System.out.println();
System.out.println("--------------------------------");
if(escape>=60)
{
System.out.println("The Cave Goblin tries to");
System.out.println("grab Alex, but misses!");
System.out.println();
System.out.println("Alex successfully escapes");
System.out.println("the battle.");
System.out.println();
System.out.println("No damage received.");
System.out.println("No stamina consumed.");
}else 
{
    System.out.println("The Goblin blocks your escape!");
System.out.println();
System.out.println("Goblin attacks!");
System.out.println();
System.out.println("Damage received : 11");
playerHealth=playerHealth-11;
System.out.println("Player health: "+playerHealth);
}
System.out.println();
System.out.println("================================");
       
    }
    

}
