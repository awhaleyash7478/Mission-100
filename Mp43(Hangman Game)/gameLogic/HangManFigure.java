package gameLogic;

public class HangManFigure {

    public void decideFigure(int lives)
    {
        System.out.println("lives here: "+lives);

        if(lives==3)
        {
            System.out.println("  +---+");
System.out.println("  |   |");
System.out.println("  O   |");
System.out.println(" /|\\  |");
System.out.println(" / \\  |");
System.out.println("      |");
System.out.println("=========");
  System.out.println("I'm perfectly fine!");
        }else if(lives==2)
        {
            System.out.println("  +---+");
System.out.println("  |   |");
System.out.println("  O   |");
System.out.println(" /|\\  |");
System.out.println("      |");
System.out.println("      |");
System.out.println("=========");
    System.out.println("Ouch! That hurts!");
        }else if(lives==1)
        {
            System.out.println("  +---+");
System.out.println("  |   |");
System.out.println("  O   |");
System.out.println("  |\\  |");
System.out.println("      |");
System.out.println("      |");
System.out.println("=========");
   System.out.println("I'm in serious pain!");

        }else 
        {
            System.out.println("  +---+");
System.out.println("  |   |");
System.out.println("      |");
System.out.println("      |");
System.out.println("      |");
System.out.println("      |");
System.out.println("=========");
 System.out.println("Game Over! I'm gone!");
 return ;
        }
        
    }

}
