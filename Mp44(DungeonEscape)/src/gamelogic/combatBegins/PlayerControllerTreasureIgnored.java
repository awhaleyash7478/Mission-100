package gamelogic.combatBegins;

import java.util.Random;
import java.util.Scanner;

import gamelogic.threads.MonsterControllerThread;

public class PlayerControllerTreasureIgnored {
    Scanner sc;
    int playerHealth=new MonsterControllerThread().getPlayerHealth(),monsterHealth=40;
    public PlayerControllerTreasureIgnored(Scanner sc)
    {
        this.sc=sc;
    }
    public void PlayerAttack()
    {
        
        int action=0;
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
while (true) {
    

System.out.print("Choose your action: ");
try {
    action=sc.nextInt();
    sc.nextLine();
} catch (Exception e) {
    System.out.println("Pls enter the valid choice");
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
   public  void normalAttack()
   {
System.out.println("Player clenches his fists and throws a powerful punch at the monster!");
        monsterHealth=monsterHealth-3;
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
System.out.println("Base Damage       : 5");
System.out.println("Goblin Defense    : 2");
System.out.println("Actual Damage     : 3");
System.out.println();
System.out.println("Goblin HP         : "+monsterHealth);
System.out.println();
System.out.println("--------------------------------");

System.out.println("================================");

    

   }
   public  void heavyAttack()
   {

       System.out.println("Alex Player all his strength and delivers a powerful double-fist strike!");
                monsterHealth=monsterHealth-6;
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
System.out.println("Base Damage       : 8");
System.out.println("Goblin Defense    : 2");
System.out.println("Actual Damage     : 6");
System.out.println();
System.out.println("Goblin HP         : "+monsterHealth);
System.out.println();
System.out.println("--------------------------------");

System.out.println("================================");


    
   }
   public void useHealthPotion()
   { System.out.println("\n========================================");
System.out.println("             NO POTIONS!");
System.out.println("========================================");
System.out.println();
System.out.println("Alex searches his inventory but finds no Health Potions!");
System.out.println();
System.out.println("\"I should have opened that treasure chest...\"");
System.out.println("\"Now I'm paying the price for ignoring it!\"");
System.out.println();
System.out.println("========================================");

   }
   public void escape()
   {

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
   public  void defense()
   {

        playerHealth=playerHealth-10;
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
;
System.out.println();
System.out.println("Defensive stance activated!");
System.out.println("Player raises his arms and braces himself to block the monster's incoming attack!");

System.out.println();
System.out.println("--------------------------------");
System.out.println("Goblin attacks!");
System.out.println();
System.out.println("Goblin Damage     : 10");
System.out.println("Damage Blocked    : 0");
System.out.println("Actual Damage     : 10");
System.out.println();
System.out.println("Alex HP           :  "+playerHealth);
System.out.println();
System.out.println("================================");

    
   } 

  
}
