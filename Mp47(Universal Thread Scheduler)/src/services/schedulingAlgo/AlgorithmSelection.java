package services.schedulingAlgo;

import java.util.Scanner;

import services.processManagement.ProcessCreation;

public class AlgorithmSelection {
  Scanner sc;
  ProcessCreation  processCreation;
    public AlgorithmSelection(Scanner sc,ProcessCreation processCreation)
    {
        this.processCreation=processCreation;
        this.sc=sc;
    }
    public void selectAlgo()
    {
     while(true){   int choice;
        System.out.println("\n========================================");
System.out.println("       CPU SCHEDULING ALGORITHMS");
System.out.println("========================================");

System.out.println("1. FCFS  - First Come First Serve");
System.out.println("2. SJF   - Shortest Job First");
System.out.println("3. SRTF  - Shortest Remaining Time First");
System.out.println("4. Priority Scheduling");
System.out.println("5. Round Robin");

System.out.println("========================================");
System.out.print("Enter your choice: ");
try {
    choice=sc.nextInt();
} catch (Exception e) {
    System.out.println("Invalid choice");
    sc.nextLine();
    continue;
}
switch(choice)
{
    case 1:
        new FCFS(sc,processCreation).algoDetails();
        break;
    case 2:
        new SJF(sc, processCreation).algoDetails();
    case 3:
        new SRTN(sc, processCreation).algoDetails();
        break;   
default:
        System.out.println("Invalid choice");
        continue;

}
    }
    }

}
