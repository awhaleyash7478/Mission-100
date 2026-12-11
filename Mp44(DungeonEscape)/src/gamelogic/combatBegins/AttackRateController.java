package gamelogic.combatBegins;

import java.util.Scanner;
import java.util.logging.Level;

import gamelogic.Level1;
import gamelogic.threads.MonsterControllerThread;

public class AttackRateController {
    Scanner sc;
     MonsterControllerThread monsterController;
    public AttackRateController(MonsterControllerThread monsterControllerThread)
    {
        this.monsterController=monsterControllerThread;
      
    }
 
   
    public void decideAttackRate()
    {
       
        if(Level1.treasureFound==true)
        {
            new PlayerControllerTreasureFound(monsterController).playerAttack();

        }

    }

    

}
