package gameLogic;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

import threads.ManageTimer;

public class StartGame {
    int count =0;
    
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
    

    public void displayWord()
    {
        int flag=0;
        String word;
        String hint;
        int lives=3;
        System.out.println("-----HangMan-----\n");
       selected=gameDatabase.getWord();
       word=selected.keySet().iterator().next();
       hint=selected.get(word);

       System.out.println("the word: "+word+"and hint : "+hint);
       int length=word.length();
       
       for(int i=1;i<=length;i++)
       {
        System.out.print("_ ");

       }
       System.out.println("\n[hint: "+hint+"]");
       System.out.println("\nTime: 15 sec");
       
       System.out.print("\nLives: ");
       for(int i=0;i<lives;i++)
       {
        System.out.print("* ");
       }
           manageTimer=new ManageTimer();

            manageTimer.setDaemon(true);
       manageTimer.start();
       System.out.println("hey hey babes its here");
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

        if(answer.toUpperCase().equals(word))
        {
            int time=15-manageTimer.actualTime;
            count++;
            
         storedTime.add(time);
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
             } catch (Exception e) {
                System.out.println("Pls enter the valid choice");
                continue;
             }  
             if(choice==1)
             {
                displayWord();
             }else if(choice==2)
             {
                 gameHistory. viewHistory(count,storedTime);
                return ;
             }else 
             {
                System.out.println("Pls enter the valid choice");
                continue;
             }
            }
           
          
        }else 
        {
          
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
             } catch (Exception e) {
                System.out.println("Pls enter the valid choice");
                continue;
             }  
             if(choice==1)
             {
                displayWord();
             }else if(choice==2)
             {
               gameHistory. viewHistory(count,storedTime);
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
