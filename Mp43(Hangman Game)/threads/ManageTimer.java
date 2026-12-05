package threads;

import gameLogic.GameHistory;
import gameLogic.HangManFigure;

public class ManageTimer extends Thread {
     public int actualTime=15;
    public void run()
    {
       

        while(true)
        {
        try {
            Thread.sleep(1000);
        } catch (Exception e) {
          return;
         
        }
        if(actualTime!=0)
        {
        actualTime=actualTime-1;

   
        
  

         
           
           
       
          if(actualTime==0)
          {
          
            System.out.println("\n-----------");
            System.out.println("Time Over..!");
              System.out.println("-----------");
              HangManFigure hangManFigure=new HangManFigure();
              hangManFigure.decideFigure(0);
            
              return ;
        
          }
        }
    }

    }
    public int returnTime()
    {
        return actualTime;
    }

}
