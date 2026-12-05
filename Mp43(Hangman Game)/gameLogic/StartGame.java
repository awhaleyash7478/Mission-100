package gameLogic;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

import threads.ManageTimer;

public class StartGame {
    int count =0;
    HangManFigure hangManFigure=new HangManFigure();

    
    ArrayList<Integer> storedTime=new ArrayList<>();
    Scanner sc;
    GameHistory gameHistory=new GameHistory();
     ManageTimer manageTimer;
    public StartGame(Scanner sc)
    {
        this.sc=sc;
    }
 GameDatabase gameDatabase=new GameDatabase();

    HashMap <String ,String>selected=new HashMap<>();
    
int lives=3;
    public void displayWord()
    {
        int flag=0;
        String word;
        String hint;
        
      //   System.out.println("-----HangMan-----\n");
      //   hangManFigure.decideFigure(lives);
        
       selected=gameDatabase.getWord();
       word=selected.keySet().iterator().next();
       hint=selected.get(word);

        System.out.println("the word: "+word+"and hint : "+hint);
      //  int length=word.length();
       
      //  for(int i=1;i<=length;i++)
      //  {
      //   System.out.print("_ ");

      //  }
      //  System.out.println("\n[hint: "+hint+"]");
      //  System.out.println("\nTime: 15 sec");
       
      //  System.out.print("\nLives: ");
      //  for(int i=0;i<lives;i++)
      //  {
      //   System.out.print("* ");

      //  }
      System.out.println("\n======================================");
System.out.println("             H A N G M A N           ");
System.out.println("======================================\n");

hangManFigure.decideFigure(lives);

System.out.println("--------------------------------------");
System.out.print("  WORD : ");

int length = word.length();

for(int i = 1; i <= length; i++)
{
    System.out.print("_  ");
}

System.out.println("\n--------------------------------------");
System.out.println("  HINT : " + hint);
System.out.println("--------------------------------------");

System.out.println("  TIME : 15 seconds");

System.out.print("  LIVES: ");
for(int i = 0; i < lives; i++)
{
    System.out.print("*  ");
}

System.out.println("\n======================================");
System.out.println("             YOUR TURN!               ");
System.out.println("======================================\n");
           manageTimer=new ManageTimer();

            manageTimer.setDaemon(true);
       manageTimer.start();
      
       if(flag==1)
        {
            displayWord();
        }else 
            {
                flag=1;      
       manageResponse(word);
       
            }

         
       

       



        
    }
    public void manageResponse(String word)
    {
      
        String answer;
        while(true)
        {
         
        System.out.print("\nYour Answer: ");
      
       
        answer=sc.nextLine();
        if(manageTimer.actualTime==0)
        {
    System.out.println("\n-----------");
   
            System.out.println("Time Over..!");
              System.out.println("-----------");
              manageTimer.interrupt();
              return ;
        }

        if(answer.toUpperCase().equals(word))
        {
            int time=15-manageTimer.actualTime;
            count++;
            
         storedTime.add(time);
         hangManFigure.decideFigure(lives);
             System.out.println("hurrah..!");
             manageTimer.interrupt();
            System.out.println("------------------------");
           System.out.println("Remaining time: "+ manageTimer.actualTime);
           System.out.println("------------------------");
           int choice;
             while(true)
             {
             System.out.println("\n1.Next Word     2.Exit");
             try {
                choice=sc.nextInt();
                sc.nextLine();
             } catch (Exception e) {
                System.out.println("Pls enter the valid choice");
                continue;
             }  
             if(choice==1)
             {
               lives=3;
               // System.out.println("hey lives reseted");
               manageTimer.interrupt();
               // System.out.println("hey thread is interruted");
                displayWord();
             }else if(choice==2)
             {
                 gameHistory. viewHistory(count,storedTime);
                lives=3;
               //  System.out.println("hey hey hey 1");
                 return ;
             }else 
             {
                System.out.println("Pls enter the valid choice");
                continue;
             }
            }
           
          
        }else 
        {
         if(lives==0)
         {
            System.out.println("----------------");
            System.out.println("  Game Over");
            System.out.println("----------------");
            //  hangManFigure.decideFigure(lives);
             manageTimer.interrupt();
             return ;
         }else 
         {
         lives--;
            hangManFigure.decideFigure(lives);
         }
      
            
          
          
            System.out.println("Oops..!");
             System.out.println("------------------------");
           System.out.println("Remaining time: "+ manageTimer.actualTime);
           System.out.println("------------------------");
           if(manageTimer.actualTime==0)
           
            {
                
             int choice;
             while(true)
             {
             System.out.println("\n1.Next Word     2.Exit");
             try {
                choice=sc.nextInt();
                 sc.nextLine();
             } catch (Exception e) {
                System.out.println("Pls enter the valid choice");
                continue;
             }  
             if(choice==1)
             {
               lives=3;
               manageTimer.interrupt();
                 System.out.println("hey thread is interruted");
                displayWord();
             }else if(choice==2)
             {
               gameHistory. viewHistory(count,storedTime);
              // System.out.println("hey lives reseted");
               // System.out.println("hey hey hey 2");
              lives=3;
               return ;
             }else 
             {
                System.out.println("Pls enter the valid choice");
                continue;
             }
            }

           }
            //  sc.nextLine();
         
           
        }
    }





        
    }


}
