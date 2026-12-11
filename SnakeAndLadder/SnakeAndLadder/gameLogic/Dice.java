package gameLogic;
import java.util.Random;

public class Dice {
    int ranNum=0;
    public int rollDice()
    {
        Random random =new Random();
        
       ranNum= random.nextInt(6)+1;
       System.out.println("random: "+ranNum);
       generatePattern();



    return ranNum;
}
public void  generatePattern()
{
    if(ranNum==1)
    {
        System.out.println(" ------- ");
System.out.println("|       |");
System.out.println("|   *   |");
System.out.println("|       |");
System.out.println(" ------- ");
    }else if(ranNum==2)
    {
        System.out.println(" ------- ");
System.out.println("| *     |");
System.out.println("|       |");
System.out.println("|     * |");
System.out.println(" ------- ");

    }else if(ranNum==3)
    {
        System.out.println(" ------- ");
System.out.println("| *     |");
System.out.println("|   *   |");
System.out.println("|     * |");
System.out.println(" ------- ");

    }else if(ranNum==4)
    {
        System.out.println(" ------- ");
System.out.println("| *   * |");
System.out.println("|       |");
System.out.println("| *   * |");
System.out.println(" ------- ");

    }else if(ranNum==5)
    {
        System.out.println(" ------- ");
System.out.println("| *   * |");
System.out.println("|   *   |");
System.out.println("| *   * |");
System.out.println(" ------- ");

    }else 
    {
        System.out.println(" ------- ");
System.out.println("| *   * |");
System.out.println("| *   * |");
System.out.println("| *   * |");
System.out.println(" ------- ");

    }

    
}


}
