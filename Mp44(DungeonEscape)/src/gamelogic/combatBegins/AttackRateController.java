package gamelogic.combatBegins;

import java.util.Scanner;
import java.util.logging.Level;

import gamelogic.Level1;

public class AttackRateController {
   
    public void decideAttackRate()
    {
        if(Level1.treasureFound==true)
        {
            new PlayerControllerTreasureFound(sc);

        }else 
        {
            new PlayerControllerTreasureIgnored(sc);
        }

    }

    

}
