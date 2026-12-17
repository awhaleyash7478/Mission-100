package services.schedulingAlgo;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Properties;
import java.util.Scanner;
import services.*;
import services.processManagement.Process;


import services.processManagement.ProcessCreation;

public class FCFS implements Algorithms {
    ProcessCreation processCreation;
    Scanner sc;
    public FCFS(Scanner sc,ProcessCreation processCreation)
    {
        this.sc=sc;
        this.processCreation=processCreation;
        
    }
    ArrayList<Process> processDetails=new ArrayList<>();
    
    ArrayList<Integer>burstTimeAl=new ArrayList<>();
   
@Override
    public void algoDetails()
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
 processDetails=processCreation.processTable(true);   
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
    execution();

 }else 
 {
    System.out.println("Invalid choice");
    sc.nextLine();
    continue;
 }
}
}
@Override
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
ArrayList<Integer>tat=new ArrayList<>();
ArrayList<Integer>wt=new ArrayList<>();
ArrayList<Integer>processNo=new ArrayList<>();
 int arrivalTime=0;
   Double avgWaitingTime=0.0;
@Override
public void execution()
{
    int turnAroundTime=0;
    int newBurstTime=0;
    int burstTime;
    int waitingTime=0;
  
    // System.out.println("before sorting: "+processDetails);
    processDetails.sort((p1, p2) ->
    Integer.compare(p1.arrivalTime, p2.arrivalTime)

);
int i=0;
// System.out.println("after sorting: "+processDetails);    
for(Process process:processDetails)
    {
      

        burstTime=process.burstTime;
          if(i==0)
        {
           
       arrivalTime=    process.arrivalTime;
        newBurstTime=arrivalTime+burstTime;
              i++;
        }else 
        {
             newBurstTime=newBurstTime+burstTime;
        }
  
        


       
        turnAroundTime=newBurstTime-process.arrivalTime;
   waitingTime=turnAroundTime-burstTime;
        tat.add(turnAroundTime);
wt.add(waitingTime);
        
        burstTimeAl.add(newBurstTime);
        processNo.add(process.pid);

    }
    Double totalWt=0.0;
    for(int  num:wt)
    {
        totalWt=totalWt+num;
        
    }
    avgWaitingTime=totalWt/wt.size();
    // ganttChart();
     CommonFunctionalities commonFunctionalities=new CommonFunctionalities(processDetails,tat,wt,processNo,burstTimeAl,arrivalTime,avgWaitingTime);
    commonFunctionalities.ganttChart();

    
    
    
 

}
// @Override
// public void ganttChart() {
    
    
//     System.out.println("\n       GANTT CHART");
// System.out.println("-----------------------------");
// for(int i=0;i<processDetails.size();i++)
// {
//     System.out.print("| ");
//     System.out.print("P"+processNo.get(i)+" ");

// }
// System.out.print("| ");
// System.out.println("\n-----------------------------");
// System.out.print(arrivalTime+"   ");
  
// for(int burstTime:burstTimeAl)
// {

//     System.out.print(burstTime+"   ");
    

// }
// System.out.println();
// finalTable();

   
// }
// @Override
// public void finalTable()
// {
//     int completionTime,turnAroundTime,waitingTime;
//     //burstTimeAl.remove(0);

//     System.out.printf("%-8s %-12s %-8s %-8s %-8s %-8s %-8s%n",
//         "PID", "Name", "AT", "BT", "CT", "TAT", "WT");

// System.out.println("----------------------------------------------------------------");

//     // for(int i=0;i<=processDetails.size();i++)
//     // {
//     //     completionTime=burstTimeAl.get(i);
 
//     //     turnAroundTime=tat.get(i);
//     //     waitingTime=wt.get(i);
     
//           int i=0;
//                  for (Process p : processDetails) {
                     
                    
//                      completionTime=burstTimeAl.get(i);
                     
//                     turnAroundTime=tat.get(i);
//                        waitingTime=wt.get(i);
//                        i++;
                    

//                     String pid="P"+p.pid;
                    
//     System.out.printf("%-8s %-12s %-8d %-8d %-8d %-8d %-8d%n",
//             pid,
//             p.processName,
//             p.arrivalTime,
//             p.burstTime,
//             completionTime,
//             turnAroundTime,
//             waitingTime);
        
//         }

//         System.out.println("\nAverage waiting time: "+avgWaitingTime);
//         // }
       
// }
    }
  









