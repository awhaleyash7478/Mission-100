package app;
import java.util.Scanner;

import gameLogic.GameBoard;

public class UserRegistration 
{
    Scanner sc;
    public UserRegistration(Scanner sc)
    {
        this.sc=sc;
    }
    
    
    private String name;
 
    public String registerUser()
  {
     int ch=0;

    System.out.println("----------Snake & Ladder------------");
    System.out.print("\nEnter your name: ");
    name=sc.nextLine();
    System.out.println("name: "+name);
   while (true) {
    
   
    System.out.println("1.Start          2.Exit");
    try {
        ch=sc.nextInt();
    } catch (Exception e) {
        System.out.println("Pls enter the valid choice");
    sc.nextLine();
        continue;
    }
       if(ch==1)
       {
        System.out.println("-------------\nYour Symbol: X\n-------------");
       GameBoard gameObj=new GameBoard(sc);
       gameObj.GameBoard(0,0);
        
       }else if(ch==2)
       {
        return name ;
       }else 
       {
        System.out.println("Pls enter the valid choice");
        continue;
       }
       break;
}


   return  name;


  }
}