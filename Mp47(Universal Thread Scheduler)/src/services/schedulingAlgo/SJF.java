package services.schedulingAlgo;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Properties;
import java.util.Scanner;

// import javafx.scene.layout.Priority;
import services.processManagement.Process;

import services.processManagement.ProcessCreation;

public class SJF implements Algorithms {
    Scanner sc;
    ProcessCreation processCreation;

    public SJF(Scanner sc,ProcessCreation processCreation)
    {
        this.sc=sc;
        this.processCreation=processCreation;

    }
    
    ArrayList<Process> processDetails=new ArrayList<>();

    @Override
    public void algoDetails() {
        System.out.println("╔══════════════════════════════════════════╗");
System.out.println("║          SCHEDULER CONFIGURATION          ║");
System.out.println("╠══════════════════════════════════════════╣");
System.out.println("║  Algorithm          : SJF                 ║");
System.out.println("║  Scheduling Type    : Non-Preemptive      ║");
System.out.println("║  Selection          : Shortest Burst Time ║");
System.out.println("║  Arrival Time       : Considered          ║");
System.out.println("║  Time Quantum       : NOT REQUIRED        ║");
System.out.println("║  Priority           : NOT CONSIDERED      ║");
System.out.println("║  Context Switch     : 0                   ║");
System.out.println("║  Tie-Breaking       : Earlier Arrival     ║");
System.out.println("║  Process Execution  : Complete Execution  ║");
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
    public void viewInfo() {
         try 
    {
        
FileReader fileReader = new FileReader("C:\\Users\\Yash\\Desktop\\Mission 100\\Mission-100\\Mp47(Universal Thread Scheduler)\\src\\services\\schedulingAlgo\\algoData\\algorithm.txt");
    BufferedReader bufferedReader=new BufferedReader(fileReader);
    Properties properties=new Properties();
    properties.load(bufferedReader);
    String info=properties.getProperty("SJF");
  System.out.println("\n"+info);
    }catch(Exception e)
    {
        e.printStackTrace();
    }
        
    }

  ArrayList<Integer>burstTimeAl=new ArrayList<>();
     ArrayList<Integer>tat=new ArrayList<>();
ArrayList<Integer>wt=new ArrayList<>();
ArrayList<Integer>processNo=new ArrayList<>();
 int arrivalTime=0;
   Double avgWaitingTime=0.0;

// PID	Name	    AT	BT	
// P1	Process1	4	8	
// P2	Process2	2	3	
// P3	Process3	5	6	
// P4	Process4	6	2	
// P5	Process5	8	4	
ArrayList<Process> removeProcess=new ArrayList<>();
    @Override
    public void execution() {
        // ArrayList<Process>processDetails1=new ArrayList<>();
        int i=0;

         int turnAroundTime=0;
    int newBurstTime=0;
    int burstTime=0;
    int waitingTime=0;
         processDetails.sort((p1, p2) ->
    Integer.compare(p1.arrivalTime, p2.arrivalTime)

);
processCreation.processTable(true);  
// System.out.println("sorted list : \n\n");
int firstArrivalTime=0;
 int minArrivalTime=0;
 ArrayList<Process> sjfSequence=new ArrayList<>();
ArrayList<Process>processDetails2=new ArrayList<>();
 for(Process process:processDetails)

    {
        if(i==0)
        {
            arrivalTime=process.arrivalTime;
            burstTime=process.burstTime;
            newBurstTime=arrivalTime+burstTime;
            i++;
            removeProcess.add(process);
            firstArrivalTime=arrivalTime;
            turnAroundTime=newBurstTime-process.arrivalTime;
                //  System.out.println("hey the process executed is: "+process.pid);  
                 processNo.add(process.pid);
                 sjfSequence.add(process);


            
        }else 
        {
            
                         for(Process process2:processDetails)
                {
                    if(!(removeProcess.contains(process2)))
                    {
                        if(process2.arrivalTime<=newBurstTime)
                        {
                            processDetails2.add(process2);

                        }
                    }
                    // }else 
                    // {
                    //     System.out.println("remove: "+process2.pid);
                    // }
                    
                }
  
                if(!(processDetails2.isEmpty()))
                {                processDetails2.sort((p1, p2) ->
    Integer.compare(p1.burstTime, p2.burstTime)

);
// processDetails=processCreation.processTable(true);  

                                        Process p3=processDetails2.get(0);
                    arrivalTime=p3.arrivalTime;
                    burstTime=p3.burstTime;
                    // System.out.println("newBursttime: "+newBurstTime);
                    // System.out.println("process: "+p3.pid+" and burst time: "+burstTime);
                    newBurstTime=newBurstTime+burstTime;
                    // System.out.println("after new burst time: "+newBurstTime);
                    // System.out.println("remove size: "+removeProcess.size());
                     removeProcess.add(p3);
                    //    System.out.println("remove size after: "+removeProcess.size());
                    //  System.out.println("before processdetails: "+processDetails2.size());
                    // processDetails2.remove(processDetails2);
                    // processDetails2.removeAll(processDetails2);
                    processDetails2.clear();
                    //  System.out.println("after processdetails: "+processDetails2.size());
                    turnAroundTime=newBurstTime-p3.arrivalTime;
                        //  System.out.println("hey the process executed is: "+process.pid);  

                    //process=p3;
                    processNo.add(p3.pid);
                    sjfSequence.add(p3);
                    
                }else 
                {
//    processDetails.sort((p1, p2) ->
//     Integer.compare(p1.arrivalTime, p2.arrivalTime)

// );
                    arrivalTime=process.arrivalTime;
                    burstTime=process.burstTime;
                    newBurstTime =arrivalTime+burstTime;
                    removeProcess.add(process);
                    turnAroundTime=newBurstTime-process.arrivalTime;
                        //  System.out.println("hey the process executed is: "+process.pid); 
                         processNo.add(process.pid); 
                         sjfSequence.add(process);


                }
            
        }
          
     
        // turnAroundTime=newBurstTime-process.arrivalTime;
   waitingTime=turnAroundTime-burstTime;
        tat.add(turnAroundTime);
wt.add(waitingTime);
        
        burstTimeAl.add(newBurstTime);
        // processNo.add(process.pid);

    }
    Double totalWt=0.0;
    for(int  num:wt)
    {
        totalWt=totalWt+num;
        
    }
    avgWaitingTime=totalWt/wt.size();
    // ganttChart();
     CommonFunctionalities commonFunctionalities=new CommonFunctionalities(sjfSequence,tat,wt,processNo,burstTimeAl,firstArrivalTime,avgWaitingTime);
    commonFunctionalities.ganttChart();


           

      
    }


}

