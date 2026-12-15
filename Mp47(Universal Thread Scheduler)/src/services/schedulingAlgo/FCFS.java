package services.schedulingAlgo;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Properties;
import java.util.Scanner;

import services.processManagement.ProcessCreation;

public class FCFS {
    ProcessCreation processCreation;
    Scanner sc;
    public FCFS(Scanner sc,ProcessCreation processCreation)
    {
        this.sc=sc;
        this.processCreation=processCreation;
        
    }
    public void displayDetails()
    {
        System.out.println("╔══════════════════════════════════════════╗");
System.out.println("║          SCHEDULER CONFIGURATION          ║");
System.out.println("╠══════════════════════════════════════════╣");
System.out.println("║  Algorithm          : FCFS                ║");
System.out.println("║  Scheduling Type    : Non-Preemptive      ║");
System.out.println("║  Time Quantum       : NOT REQUIRED        ║");
System.out.println("║  Priority           : NOT CONSIDERED      ║");
System.out.println("║  Context Switch     : 0                   ║");
System.out.println("║  Tie-Breaking       : Earlier Arrival     ║");
System.out.println("╚══════════════════════════════════════════╝");
 processCreation.processTable(true);   
 int choice=0;
 while(true)
 {
 System.out.println("\n1.View Info     2.Continue");
 try
 {
    choice=sc.nextInt();
 } catch(Exception e)
 {
    System.out.println("Invalid choice");
    sc.nextLine();
    continue;
 }
 if(choice==1)
 {

    viewInfo();
 }else if(choice==2)
 {


 }else 
 {
    System.out.println("Invalid choice");
    sc.nextLine();
    continue;
 }
}
}
public  void viewInfo()
{
    try 
    {
        
FileReader fileReader = new FileReader(
    "src\\services\\schedulingAlgo\\algoData\\algorithm.txt"
);
    BufferedReader bufferedReader=new BufferedReader(fileReader);
    Properties properties=new Properties();
    properties.load(bufferedReader);
    String info=properties.getProperty("FCFS");
  System.out.println("\n"+info);
    }catch(Exception e)
    {
        e.printStackTrace();
    }
}

public void fcfsExecution()
{
 

}




}
