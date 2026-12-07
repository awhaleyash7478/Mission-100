package gamelogic;

public class Level1 {
    public void level1Intro()
    {
        System.out.println("You wake up inside an ancient underground dungeon\n You hear water dripping somewhere nearby.\nThere is a stone passage ahead.");
        System.out.println("========================================\n");
        System.out.println("               LEVEL 1");
        System.out.println("========================================");
        System.out.println("HEALTH  : 100/100\nSTAMINA : 80/80\nGOLD    : 0");


generateDungeon();

System.out.println("\nP = Player");
System.out.println("M = Monster");
System.out.println("T = Treasure");
System.out.println("# = Wall");
System.out.println("E = Exit");
System.out.println("\n========================================");
System.out.println("T = UP");
System.out.println("B = DOWN");
System.out.println("L = LEFT");
System.out.println("R = RIGHT");

manageMoves();




    }
    public void manageMoves()
    {
        //manage the player moves
    }

public void generateDungeon()
    {                           
        System.out.println("+---+---+---+---+---+");
        for(int i=0;i<3;i++)
        {
            for(int j=0;j<5;j++)
            {
                if(j==0 && i==0)
                {
                     System.out.print("|P  ");
                    
                }else if((j==2 && i==0) ||((j==0)&&i==1) || (j==3)&&(i==1))
                {
                    System.out.print("|#  ");
                    
                    
                }else if((j==3 && i==0) || (j==2) &&(i==2))
                {
                    System.out.print("|M  ");
                }else if(j==1 && i==1)
                {
                    System.out.print("|T  ");
                }else if(j==4 && i==2)
                {
                    System.out.print("|E  ");
                }
                else 
                {                System.out.print("|   ");
                
            }}
            System.out.print("|");
            System.out.println("\n+---+---+---+---+---+");
        }
        
    }


}
