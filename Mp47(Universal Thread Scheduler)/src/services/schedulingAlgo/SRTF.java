package services.schedulingAlgo;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Properties;
import java.util.Scanner;

import services.processManagement.ProcessCreation;
import services.processManagement.Process;

public class SRTF implements Algorithms{
    Scanner sc;
    ProcessCreation processCreation;

    public SRTF(Scanner sc,ProcessCreation processCreation)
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
System.out.println("║  Algorithm          : SRTF                ║");
System.out.println("║  Scheduling Type    : Preemptive          ║");
System.out.println("║  Selection          : Shortest Remaining  ║");
System.out.println("║                       Time First          ║");
System.out.println("║  Arrival Time       : Considered          ║");
System.out.println("║  Time Quantum       : NOT REQUIRED        ║");
System.out.println("║  Priority           : NOT CONSIDERED      ║");
System.out.println("║  Context Switch     : 0                   ║");
System.out.println("║  Tie-Breaking       : Earlier Arrival     ║");
System.out.println("║  Process Execution  : Preemptive          ║");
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
    String info=properties.getProperty("SRTN");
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
    

    @Override
    public void execution() {
         int i=0;

         int turnAroundTime=0;
    int remainingTime=0;
    int burstTime=0;
    int waitingTime=0;
         processDetails.sort((p1, p2) ->
    Integer.compare(p1.arrivalTime, p2.arrivalTime)

);
processCreation.processTable(true);  
// System.out.println("sorted list : \n\n");
int firstArrivalTime=0;
int timeUnit=1;
int arrivalTime=0;
 int minArrivalTime=0;
 ArrayList<Process> remainingProcesss=new ArrayList<>();
 ArrayList<Process> srtnSequence=new ArrayList<>();
ArrayList<Process>completedProcess=new ArrayList<>();
int originalProcessDetailsSize=processDetails.size();
ArrayList<Process>finaltablesequence=new ArrayList<>();
ArrayList<Process> burstTimeSameAl=new ArrayList<>();
while(completedProcess.size()!=originalProcessDetailsSize)
{
    if(!completedProcess.isEmpty())
    {
    processDetails.removeAll(completedProcess);
    }
        for(Process process:processDetails)

    {
        if(completedProcess.contains(process))
        {
            continue;
        }
        if(i==0)
        {
            arrivalTime=process.arrivalTime;
            burstTime=process.burstTime;

            for(Process process2:processDetails)
            {
                if(arrivalTime>=process2.arrivalTime && burstTime>process2.burstTime)
                {
                    arrivalTime=process2.arrivalTime;
                    burstTime=process2.burstTime;
                    process=process2;
                }
            }
            remainingTime=burstTime-timeUnit;
            process.burstTime=remainingTime;
            firstArrivalTime=arrivalTime;
            i++;
            srtnSequence.add(process);
            //  processNo.add(process.pid);
             if(remainingTime==0)
{
    completedProcess.add(process);
                        turnAroundTime=(arrivalTime+1)-process.arrivalTime;
                           waitingTime=turnAroundTime-burstTime;
        tat.add(turnAroundTime);
wt.add(waitingTime);
burstTimeAl.add(arrivalTime);
finaltablesequence.add(process);
processNo.add(process.pid);

        

}else 
{
    //   tat.add(0)
        remainingProcesss.add(process);
}

             arrivalTime++;
         



            
        }else
        {
            if(process.arrivalTime<=arrivalTime)
            {
              //  arrivalTime=process.arrivalTime;
                burstTime=process.burstTime;
                for(Process process2:processDetails)
                {
                    if(process2.arrivalTime<=arrivalTime && process2.burstTime<=burstTime && !completedProcess.contains(process2))
                    {
                        if(burstTime==process2.burstTime)
                        {
                            burstTimeSameAl.removeAll(completedProcess);
                         
                            burstTimeSameAl.add(process2);
                            burstTimeSameAl.sort((p1, p2) ->
    Integer.compare(p1.arrivalTime, p2.arrivalTime)
    

);
process=burstTimeSameAl.get(0);
burstTime=process.burstTime;

// process=process2;
                        
}else 
{
                        // arrivalTime=process2.arrivalTime;
                        burstTime=process2.burstTime;
                        process=process2;
}
                    }
                }
                burstTimeSameAl.clear();
                remainingTime=burstTime-timeUnit;
                if(remainingTime==0)
                {
                    processNo.add(process.pid);
                    completedProcess.add(process);
                    turnAroundTime=(arrivalTime+1)-process.arrivalTime;
                       waitingTime=turnAroundTime-burstTime;
        tat.add(turnAroundTime);
wt.add(waitingTime);
burstTimeAl.add(arrivalTime);
finaltablesequence.add(process);
        
                    
                }else if(!remainingProcesss.contains(process))
                {
                    //   tat.add(0);
                     remainingProcesss.add(process);
                }
                 process.burstTime=remainingTime;
            
            
            srtnSequence.add(process);
            //  processNo.add(process.pid);
             arrivalTime++;
            
             

            }else 
            {
                                
                    remainingProcesss.removeAll(completedProcess);
                
                         remainingProcesss.sort((p1, p2) ->
    Integer.compare(p1.burstTime, p2.burstTime)

);
    if(!remainingProcesss.isEmpty())
    {
     process=remainingProcesss.get(0);
    }
                // arrivalTime=process.arrivalTime;
                burstTime=process.burstTime;
                  remainingTime=burstTime-timeUnit;
                  if(remainingTime==0)
                {
                    processNo.add(process.pid);
                    completedProcess.add(process);
                    finaltablesequence.add(process);

                    turnAroundTime=(arrivalTime+1)-process.arrivalTime;
                       waitingTime=turnAroundTime-burstTime;
        tat.add(turnAroundTime);
wt.add(waitingTime);
burstTimeAl.add(arrivalTime);

        
                }else if(!remainingProcesss.contains(process))
             {
                // tat.add(0);
             remainingProcesss.add(process);
             }  
                 process.burstTime=remainingTime;
            
            
            srtnSequence.add(process);
            //  processNo.add(process.pid);
             arrivalTime++;
             


            }

            

        }


      // turnAroundTime=newBurstTime-process.arrivalTime;
//    waitingTime=turnAroundTime-burstTime;
        //  tat.add(0);
// wt.add(waitingTime);
        
        // burstTimeAl.add(arrivalTime);

        
    }
}
  Double totalWt=0.0;
    for(int  num:wt)
    {
        totalWt=totalWt+num;
        
    }
    avgWaitingTime=totalWt/wt.size();
    // ganttChart();
     CommonFunctionalities commonFunctionalities=new CommonFunctionalities(finaltablesequence,tat,wt,processNo,burstTimeAl,firstArrivalTime,avgWaitingTime);
    commonFunctionalities.ganttChart();


}
}
