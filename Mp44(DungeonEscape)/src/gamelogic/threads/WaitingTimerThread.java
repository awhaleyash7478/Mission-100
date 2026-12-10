package gamelogic.threads;

public class WaitingTimerThread  extends  Thread{
    public void run()
    {
        try {
            
            System.out.println("\n☠ A MONSTER APPROACHES! PREPARE FOR BATTLE...");
System.out.println("⚔ COMBAT INITIATING IN 5 SECONDS...");
  Thread.sleep(5000);
        } catch (Exception e) {
         e.printStackTrace();
        }
    }

}
