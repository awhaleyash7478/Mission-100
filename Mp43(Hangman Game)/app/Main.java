package app;

import java.util.Scanner;

import gameLogic.GameDashboard;

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        GameDashboard gameDash=new GameDashboard(sc);
        gameDash.dashBoard();
    }
}
