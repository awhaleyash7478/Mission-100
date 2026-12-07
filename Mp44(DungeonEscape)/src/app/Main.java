package app;

import java.util.Scanner;

import gamelogic.GameDashBoard;

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        GameDashBoard gameDashBoard=new GameDashBoard(sc);
        gameDashBoard.gameDashboard();
    }
    

}
