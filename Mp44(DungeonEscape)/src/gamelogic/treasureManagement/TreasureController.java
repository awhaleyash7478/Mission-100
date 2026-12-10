package gamelogic.treasureManagement;

import java.util.Scanner;

import gamelogic.Level1;

public class TreasureController {
    Scanner sc;

    public TreasureController(Scanner sc) {
        this.sc = sc;
    }

    public void displayTreasure() {
       
    

        System.out.println("================================");
        System.out.println("         TREASURE FOUND!");
        System.out.println("================================");

        System.out.println("You discovered:\n");

        System.out.println(" 1. Gold Coins           +50");
        System.out.println(" 2. Health Potion        +1");
        System.out.println(" 3. Rusty Pickaxe        +1");
        System.out.println(" 4. Dungeon Map Fragment +1");

        System.out.println("\n");
        System.out.println("================================================");
        System.out.println("              ✦ MAP FRAGMENT ✦");
        System.out.println("================================================");

        System.out.println();
        System.out.println("       The ancient fragment begins to glow...");
        System.out.println();
        System.out.println("       A mysterious symbol appears on it.");
        System.out.println();
        System.out.println("------------------------------------------------");
        System.out.println("              MAP FRAGMENT DISCOVERED!");
        System.out.println("------------------------------------------------");
        System.out.println();
        System.out.println("       A hidden passage may exist");
        System.out.println("       inside the northern wall.");
        System.out.println();
        System.out.println("================================================");
        System.out.println("          Something is hidden nearby...");
        System.out.println("================================================");
        System.out.println();
       
        System.out.println("+---+---+---+---+---+");
System.out.println("|   |   |#  |M  |   |");
System.out.println("+---+---+---+---+---+");
System.out.println("|#  |p  |   |#  |   |");
System.out.println("+---+---+---+---+---+");
System.out.println("|   |   |M  |   |E  |");
System.out.println("+---+---+---+---+---+");
        
        
         
         System.out.println("The Dungeon Map reveals the hidden exit (E)! Find your way out!");
    

    }

    public void manageTreasure() {
        int action = 0;
        while (true) {
            System.out.println("\n========================================");
            System.out.println("           MYSTERIOUS CHEST");
            System.out.println("========================================\n");

            System.out.println("  1. Open the chest");

            System.out.println("  2. Leave it alone");

            System.out.println("\n----------------------------------------");
            System.out.print("Choose your action: ");

            try {
                action = sc.nextInt();
            } catch (Exception e) {
                System.out.println("Pls choose the valid action");

            }
            if (action == 1) {
                displayTreasure();
            } else if (action == 2) {
                leaveTreasure();
            }
        }
    }

    public void leaveTreasure() {
        System.out.println("\n========================================");
System.out.println("             TREASURE CHEST");
System.out.println("========================================\n");

System.out.println("       Alex leaves the chest untouched.");
System.out.println();
System.out.println("       No items collected.");
System.out.println("       No traps triggered.");

System.out.println("\n========================================");

    }

}
