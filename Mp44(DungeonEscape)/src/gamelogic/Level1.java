package gamelogic;

import java.util.Scanner;

import gamelogic.combatBegins.MonsterController;
import gamelogic.treasureManagement.TreasureController;

public class Level1 {
    int flag=0;
 public   static boolean treasureFound=false;
  
       int m=0,n=0;
          int treasure=0;
 MonsterController monsterController;
    Scanner sc;
   
    public Level1(Scanner sc)
    {
        this.sc=sc;
      monsterController  =new MonsterController(sc);
    }
     
    public void level1Intro()
    {
        System.out.println("You wake up inside an ancient underground dungeon\n You hear water dripping somewhere nearby.\nThere is a stone passage ahead.");
        System.out.println("========================================\n");
        System.out.println("               LEVEL 1");
        System.out.println("========================================");
        System.out.println("HEALTH  : 100/100\nSTAMINA : 80/80\nGOLD    : 0");


        System.out.println("hey the flag is: "+flag);
generateDungeon();
flag=1;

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
         
        
        String move;
        while (true) {
            
        
        System.out.print("\nYour Move: ");
        move=sc.nextLine();
        
     
        

//  +---+---+---+---+---+
// |P  |   |#  |M  |   |
// +---+---+---+---+---+
// |#  |T  |   |#  |   |
// +---+---+---+---+---+
// |   |   |M  |   |E  |
// +---+---+---+---+---+

   if(move.length()>1 )
        {
          System.out.println("Pls enter the valid input");
continue;
        }else 
        {
            
           
            
if(move.toUpperCase().equals("R"))
{

    if(n==0 && m==1)
    {
    n=1;
    }else 
    {
        n++;
    }
      
     if(n>4)
    {
        String star="*";
        System.out.println("\n"+star.repeat(40));
        System.out.println("There is no passage to your left.");
        System.out.println(star.repeat(40));
        n=4;
        generateDungeon();
        continue;
    }
  

    generateDungeon();
   

}else if(move.toUpperCase().equals("L") )
{
     
      if(n>0)
      {
        
    n--;
      }
    else 
    {
        String star="*";
        System.out.println("\n"+star.repeat(40));
        System.out.println("There is no passage to your left.");
        System.out.println(star.repeat(40));
        n=0;
         generateDungeon();
        continue;
    }
    
    // System.out.println("hey the current value of n: "+n);
    //  System.out.println("j in l:"+n);
     generateDungeon();
   
    
}else if(move.toUpperCase().equals("T"))
{
  m--;
  if(m<0)
  {
     String star="*";
        System.out.println("\n"+star.repeat(40));
        System.out.println("There is no passage to your left.");
        System.out.println(star.repeat(40));
        m=0;
        generateDungeon();
        
  }else 
  {
  generateDungeon();
  }
}else if(move.toUpperCase().equals("B"))
{
    m++;
    if(m>2)
    {
 String star="*";
        System.out.println("\n"+star.repeat(40));
        System.out.println("There is no passage to your left.");
        System.out.println(star.repeat(40));
        m=2;
        generateDungeon();
    }
else 
{
    generateDungeon();
}
}else 
{
    System.out.println("Pls enter the valid move");
    continue;
}
        }
    }


    


        
    }
    public void monsterDisplayMsg()
    {
        String star="*";
        System.out.println();
        System.out.println(star.repeat(25));
        System.out.println("A CAVE GOBLIN HAS APPEARED!");
         System.out.println(star.repeat(25));
         monsterController.monsterDetails();
     
        
    }
    public void wallDisplayMsg()
    {
         String star="*";
                System.out.println("\n"+star.repeat(55));
                System.out.println("THUD!");
                System.out.println("Alex tried moving forward, but an ancient stone wall\nblocks the passage.");
                System.out.println(star.repeat(55));
               if(n>0)
               {
               
                n--;
                generateDungeon();
               }else 
               {
                
                if(m==1 &&n==0)
                {
                    
                    n=1;
                    generateDungeon();
                }
               }
              
               
    }
    public void treasureDisplayMsg()
    {
        treasureFound=true;
        new TreasureController(sc).displayTreasure();
        // generateDungeon();
     
        
        

    }
    public void displayExitMsg()
    {
        System.out.println("╔══════════════════════════════════════╗");
System.out.println("          ☠ DUNGEON ESCAPED ☠");
System.out.println("╚══════════════════════════════════════╝");
System.out.println();
System.out.println("The Forgotten Dungeon has finally fallen...");
System.out.println();
System.out.println("ALEX IS THE FIRST TO ESCAPE ALIVE!");
System.out.println();
System.out.println("But something was watching from the shadows...");
System.out.println();
System.out.println("Was escaping really the end?");
System.out.println();
System.out.println("          THE NIGHT ISN'T OVER...");
System.out.println();
System.out.println("╔══════════════════════════════════════╗");
System.out.println("             END... FOR NOW.");
System.out.println("╚══════════════════════════════════════╝");
return ;
    }

public void generateDungeon()
    {  
     

     
        
        //  System.out.println("m:"+m+"n:"+n);
        // if((m==0 && n==2)||(m==1 && n==0) )
        // {
        //     wallDisplayMsg();
        //     return ;
        // }
       
        
        
        
        System.out.println("+---+---+---+---+---+");
        for(int i=0;i<3;i++)
        {
            for(int j=0;j<5;j++)
            {
                if(flag==1)
                {
                if(i==m && j==n)
                {
                     if((i==1 && j==1) && treasure==0)
                    {
            treasure=1;
                  
                    }else if((i==0 && j==2)||(i==1 && j==0) || (i==1 &&j==3))
                    {
                        wallDisplayMsg();
                        return ;
                    }else if((m==0 && n==3)||(m==2 &&n==2))
                    {
                        monsterDisplayMsg();
                    return ;
                    }else if(m==2 && n==4 )
                    {
                        if(treasureFound==true)
                        {
                            displayExitMsg();
                            return ;
                        }

                    }
                    
                    
                     System.out.print("|P  ");
                     continue;
                    
                
            }
        }
            
                if((j==0 && i==0) && flag==0 )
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
                }else if((j==4 && i==2) && treasureFound==true)
                {
                    System.out.print("|E  ");
                }
                else 
                {   
                                 System.out.print("|   ");
                
            }}
             System.out.print("|");
            System.out.println("\n+---+---+---+---+---+");
        }
        if(treasure==1)
        {
            treasure=2;
            treasureDisplayMsg();
            return ;
        }
    }


}
