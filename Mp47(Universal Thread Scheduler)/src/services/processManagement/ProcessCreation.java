package services.processManagement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;
import java.util.Scanner;

import services.Dashboard;



public class ProcessCreation  {
    Scanner sc;
    public ProcessCreation(Scanner sc)
{
    this.sc=sc;
}



int pid=0;
ArrayList<Process>processDetails=new ArrayList<>();
public void viewAllProcesses()
{
    processTable(false);
}
public void randomCreation()
{
    int count=0;
    while(true)
    {
    
    System.out.print("Enter the number of processes: ");
    try {
        count=sc.nextInt();
     sc.nextLine();
    } catch (Exception e) {
        System.out.println("Invalid number");
        sc.nextLine();
        continue;
    } 
    break;
}
 for(int i=1;i<=count;i++)
 {
    Process process=new Process();
    process.processName="Process"+i;

    Random arrivalTime=new Random();
    process.arrivalTime=arrivalTime.nextInt(0,10 );
    Random burstTime=new Random();
    process.burstTime=burstTime.nextInt(1, 15);
    Random priority=new Random();
    process.priority=priority.nextInt(1, 5);
    pid++;
    process.pid=pid;
    processDetails.add(process);
 }
    processTable(false);
}
public void manualCreation()
{
   
    Process process=new Process();
    

   
   
  System.out.println("---------------------------------------------");
    System.out.println("Please Provide the Following process info");
    System.out.println("---------------------------------------------");
    System.out.println();
    System.out.print("Process name: ");
  process. processName=sc.nextLine();
    while(true)
    {
    System.out.print("Arrival time: ");
    try {
       process. arrivalTime=sc.nextInt();
    } catch (Exception e) {
    System.out.println("Invalid Arrival time");
   sc.nextLine();
    continue;
    }
   break;

}
while (true) {
     System.out.print("Burst time: ");
     try {
       process. burstTime=sc.nextInt();
     } catch (Exception e) {
        System.out.println("Invalid Burst time");
        sc.nextLine();
        continue;
     }
     break;
     
    
} 
while (true) {
    System.out.print("Process Priority: ");
    try {
       process. priority=sc.nextInt();
    } catch (Exception e) {
        System.out.println("Invalid Priority");
        sc.nextLine();
        continue;
    }
    break;
    
}
pid++;
process.pid=pid;

processDetails.add(process);
processTable(false);




}

public ArrayList<Process> processTable(boolean value)
{
    // System.out.println("value: "+value);
    int arrivalTime;
    String processName;
    int burstTime;
    int priority;
    int  pid=0;
    String processId;
    System.out.println("+-------+------------+------------+------------+------------+");
System.out.println("| PID   | Name       | AT         | BT         | Priority   |");
System.out.println("+-------+------------+------------+------------+------------+");
        for(Process p:processDetails)
    {
        processName=p.processName;
        arrivalTime=p.arrivalTime;
        burstTime=p.burstTime;
        priority=p.priority;
        pid=p.pid;
        processId="P"+pid;
        System.out.printf("| %-5s | %-10s | %-10d | %-10d | %-10d |%n",
        processId,processName, arrivalTime, burstTime, priority);

    }
    
System.out.println("+-------+------------+------------+------------+------------+");

int choice=0;
while(value==false)
{
System.out.println("1.Add new Process      2.Main menu");
try {
    choice=sc.nextInt();
    sc.nextLine();
} catch (Exception e) {
  System.out.println("Invalid choice");
  sc.nextLine();
  continue;
}
if(choice==1)
{
manualCreation();
}else if(choice==2)
{
       return null;
}else 
{
    System.out.println("Invalid choice");
    sc.nextLine();
    continue;
}
break;

}
return processDetails;    


    
    
    
   

}
}
