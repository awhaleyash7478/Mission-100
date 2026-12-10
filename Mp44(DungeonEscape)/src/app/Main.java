package app;

import java.util.Scanner;

import gamelogic.GameDashBoard;
import gamelogic.combatBegins.MonsterController;

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        GameDashBoard gameDashBoard=new GameDashBoard(sc);
        MonsterController monsterController=new MonsterController(sc);
        gameDashBoard.gameDashboard();
    }
    

}
