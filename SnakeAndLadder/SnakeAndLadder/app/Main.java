package app;
import java.util.Scanner;
import gameLogic.*;
import startGame.StartGame;

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        UserRegistration userObj=new UserRegistration(sc);
        
       String name= userObj.registerUser();

    
       StartGame startObj=new StartGame(sc);
       
            startObj.setName(name);
       startObj.play();
    
    }


    
}
