package app;

import java.util.Scanner;

import gameLogic.GameDashboard;
import gameLogic.StartGame;

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        GameDashboard gameDash=new GameDashboard(sc);
        StartGame startGame=new StartGame(sc);
        gameDash.dashBoard();
    }
}
