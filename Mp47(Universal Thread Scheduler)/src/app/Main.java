package app;

import java.util.Scanner;

import services.Dashboard;

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        new Dashboard(sc).viewDashBoard();
        
    }
    
}
