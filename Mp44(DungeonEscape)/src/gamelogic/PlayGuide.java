package gamelogic;
import java.io.*;

public class PlayGuide {

    public void viewGuide() 
    {
       
        try 
        {
        FileReader fileReader=new FileReader("Mission-100\\Mp44(DungeonEscape)\\src\\gameData\\gameGuide.txt");
        
        BufferedReader bufferedReader=new BufferedReader(fileReader);
        String line=bufferedReader.readLine();
        
        while(line!=null)
        {
            System.out.println(line);
            line=bufferedReader.readLine();
        }
        bufferedReader.close();
         

    }catch(Exception e)
    {
        e.printStackTrace();
    }
       



    }

}
