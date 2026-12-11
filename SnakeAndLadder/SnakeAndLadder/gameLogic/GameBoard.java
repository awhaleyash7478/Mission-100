package gameLogic;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;

import startGame.StartGame;

public class GameBoard {
    Scanner sc;
     public GameBoard(Scanner sc)
    {
        this.sc=sc;
    }
    int randNum=0;
     int compRes=0;

    HashSet<Integer> ladderStart = new HashSet<>(Arrays.asList(4, 13, 33, 42, 50, 62, 74));

HashSet<Integer> snakeStart = new HashSet<>(Arrays.asList(27, 40, 43, 54, 66, 89, 99));
    HashSet<Integer> ladderEnd = new HashSet<>(Arrays.asList(25, 46, 49, 63, 69, 81, 92));

    HashSet<Integer> snakeEnd = new HashSet<>(Arrays.asList(5, 3, 18, 31, 45, 53, 41));
int counter=2;
    public int GameBoard(int ranNum,int compres)
    {






        if((snakeStart.contains(ranNum) || ladderStart.contains(ranNum)))
        {
            randNum= new CalculateMoves().calculateMoves(ranNum,compres);



        }else if((snakeStart.contains(compres))||(ladderStart.contains(compres)))
        {
            compRes= new CalculateMoves().calculateMoves(ranNum,compres);



        }

        if(counter%2==0) {
//            System.out.println("Before addition: " + randNum);
//            System.out.println("Incoming dice value: " + ranNum);

            randNum += ranNum;
            if(ranNum==100)
            {
                System.out.println("-----------------------------");
                System.out.println("You are the Winner");
                System.out.println("-----------------------------");
                return 1;
            }
            counter++;
        }else
        {

            compRes+=compres;

            if(compres==100)
            {
                System.out.println("-----------------------------");

                System.out.println("Computer is the winner");

                System.out.println("-----------------------------");
                return 1;
            }
            counter++;
        }




//        System.out.println("hey yash  we are: "+randNum);
//      System.out.println("computer: "+compRes);








        int count=100;
        char val1='X';
        char val2='O';

        System.out.println("\n[End]");
        for(int i=1;i<=10;i++)
        {
//            System.out.println("count: "+count);



             if(count<=10)
                {
                    count=1;

                }

            System.out.println("+------+------+------+------+------+------+------+------+------+------+");
            for( int j=1;j<=10;j++) {
                if(compRes==count && randNum==count)
                {
                    System.out.print("| " + val1 + " " + val2 + "  ");

                    count++;


                }else if(compRes==count)
                {


                    System.out.print("|  " + val2 + "   ");
                    if (count > 10) {
                        count--;
                    } else {

                        count++;
                    }

                }else if (randNum == count) {

                    System.out.print("|  " + val1 + "   ");
                    if (count > 10) {
                        count--;
                    } else {

                        count++;
                    }




                } else if(count!=randNum)
                {

                    if (count == 10) {
                        System.out.print("| " + count + "   ");
                        break;
                    }
                if (count == 100) {
                    System.out.print("| " + count + "  ");
                } else if (count < 10) {
                    if (count == 1) {
                        if(randNum!=0 ||compRes!=0) {

                            System.out.print("|  " + count + "   ");
                            count++;

                        }else {


                            System.out.print("| " + val1 + " " + val2 + "  ");

                            count++;

                        }
                    } else {
                        if (snakeStart.contains(count) || snakeEnd.contains(count)) {
                            System.out.print("|  " + count + "S  ");
                            count++;


                        } else if (ladderStart.contains(count) || ladderEnd.contains(count)) {
                            System.out.print("|  " + count + "L  ");
                            count++;

                        } else {
                            System.out.print("|  " + count + "   ");
                            count++;

                        }


                    }
                } else {
                    if (snakeStart.contains(count) || snakeEnd.contains(count)) {
                        System.out.print("| " + count + "S  ");


                    } else if (ladderStart.contains(count) || ladderEnd.contains(count)) {
                        System.out.print("| " + count + "L  ");


                    } else {

                        System.out.print("| " + count + "   ");
                    }
                }
                if (count > 10) {
                    count--;
                }
            }
        }

            System.out.println("|");
        }


               System.out.println("+------+------+------+------+------+------+------+------+------+------+");

             System.out.println("[Start]\n");


             if(ladderEnd.contains(randNum)||ladderEnd.contains(compRes))
             {

                 System.out.println("----------------------------------------");
                 System.out.println("            Hurrah...!");
                 System.out.println("----------------------------------------");
             }else if(snakeStart.contains(randNum)||snakeStart.contains(compRes))

             {
                 System.out.println("----------------------------------------");
                 System.out.println( "            Oops...!");
                 System.out.println("----------------------------------------");
             }
             return  0;
    }

}
