package gamelogic;
import java.io.*;
import java.util.Properties;
import java.util.Scanner;

public class CharacterInfo {
  

    Scanner sc;
    public CharacterInfo(Scanner sc)
    {
        this.sc=sc;
    }
    public void charInfo()
    {
        String charName;
        System.out.println("========================================");
         System.out.println("        CREATE CHARACTER");
        System.out.println("========================================");

        System.out.print("\nEnter your character name: ");
       charName=sc.nextLine();
   try 
   {
     Properties properties=new Properties();
     
      
       FileReader fileReader=new FileReader("Mission-100\\Mp44(DungeonEscape)\\src\\gameData\\characterinfo.txt");
        properties.load(fileReader);
        
 
    
       
    properties.setProperty("name", charName);
     try (FileWriter writer = new FileWriter("Mission-100\\Mp44(DungeonEscape)\\src\\gameData\\characterinfo.txt")) {
        properties.store(writer, "Player Information");
    }

    
   }catch(Exception e)
   {
    e.printStackTrace();
   }
   System.out.println("Your Character name is: "+charName);


   
  


   viewCharStatus();

        

    }

    
    public void viewCharStatus()
    {
        String name=null,weapon=null,armor=null;
        int level=0,experience=0,health=0,stamina=0,gold=0;
        try {
            Properties properties=new Properties();
            FileReader fileReader=new FileReader("Mission-100\\Mp44(DungeonEscape)\\src\\gameData\\characterinfo.txt");
            BufferedReader bufferedReader=new BufferedReader(fileReader);
            properties.load(bufferedReader);
           name= properties.getProperty("name");
           level= Integer.parseInt(properties.getProperty("level"));
           experience=Integer.parseInt(properties.getProperty("experience"));
           health=Integer.parseInt(properties.getProperty("health"));
           stamina=Integer.parseInt(properties.getProperty("stamina"));
           gold=Integer.parseInt(properties.getProperty("gold"));
           weapon=properties.getProperty("weapon");
           armor=properties.getProperty("armor");
            

          

            

        } catch (Exception e) {
            e.printStackTrace();
        }
    
        System.out.println("========================================");
        System.out.println("           PLAYER STATUS");
        System.out.println("========================================");

        System.out.println("Name: "+name);
        System.out.println("Level: "+level);
        System.out.println("Experience: "+experience);
        System.out.println("\nHealth: "+health);
        System.out.println("Stamina: "+stamina);
        System.out.println("Gold: "+gold);
        System.out.println("\nWeapon: "+weapon);
        System.out.println("\nArmor: "+armor);
        
        System.out.println("\n========================================");
    

        while(true)
        {
           System.out.println("\n1.View Commands      2.Continue");
           int ch=0;
           try {
            ch=sc.nextInt();
            sc.nextLine();
           } catch (Exception e) {
            System.out.println("Pls enter the valid choice");
            continue;
           }
           if(ch==1)
           {
            viewCommands();
           }else if(ch==2)
           {
            new  Level1(sc).level1Intro();
           }else 
           {
            System.out.println("Pls enter the valid option");
            continue;
           }
        }



    }
    public void viewCommands()
    {
        System.out.println("========== COMMANDS ==========");
System.out.println("(Type the following commands)");
System.out.println("\nT - Top / Move Up");
System.out.println("B - Bottom / Move Down");
System.out.println("L - Left");
System.out.println("R - Right");
System.out.println("I - Inventory");
System.out.println("C - Character Status");
System.out.println("M - Map");
System.out.println("H - Help");
    }


}
