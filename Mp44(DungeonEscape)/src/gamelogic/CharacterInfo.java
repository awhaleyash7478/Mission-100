package gamelogic;
import java.io.*;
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
  
       PrintWriter printWriter=new PrintWriter("Mission-100\\Mp44(DungeonEscape)\\src\\gameData\\characterinfo.txt");
       printWriter.write(charName);
       printWriter.close();
   }catch(Exception e)
   {
    e.printStackTrace();
   }
   System.out.println("Your Character name is: "+charName);
   
  


   viewCharStatus();

        

    }

    
    public void viewCharStatus()
    {
        String charName;
        try {
    FileReader fileReader=new FileReader("Mission-100\\Mp44(DungeonEscape)\\src\\gameData\\characterinfo.txt");
    BufferedReader bufferedReader=new BufferedReader(fileReader);
    charName=bufferedReader.readLine();
     System.out.println("Your Character name is: "+charName);

   } catch (Exception e) {
   e.printStackTrace();
   }
        try {
            FileReader fileReader=new FileReader("Mission-100\\Mp44(DungeonEscape)\\src\\gameData\\characterinfo.txt");
            BufferedReader bufferedReader=new BufferedReader(fileReader);
            String line=bufferedReader.readLine();
            while (line!=null) {
                 System.out.println(line);
            line=bufferedReader.readLine();


                
            }
            bufferedReader.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        





    }


}
