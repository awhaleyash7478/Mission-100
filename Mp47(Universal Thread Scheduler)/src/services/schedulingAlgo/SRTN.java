package services.schedulingAlgo;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Properties;
import java.util.Scanner;
import services.processManagement.Process;

import services.processManagement.ProcessCreation;

public class SRTN implements Algorithms {

    Scanner sc;
    ProcessCreation processCreation;
    public SRTN(Scanner sc,ProcessCreation processCreation)
    {
        
        this.sc=sc;
        this.processCreation=processCreation;

    
    }
     ArrayList<Process> processDetails=new ArrayList<>();

    @Override
    public void algoDetails() {System.out.println("╔══════════════════════════════════════════╗");
System.out.println("║          SCHEDULER CONFIGURATION          ║");
System.out.println("╠══════════════════════════════════════════╣");
System.out.println("║  Algorithm          : SRTN                ║");
System.out.println("║  Scheduling Type    : Preemptive          ║");
System.out.println("║  Selection          : Shortest Remaining  ║");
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
ArrayList<Process> remainingProcess=new ArrayList<>();

   Double avgWaitingTime=0.0;
   int firstArrivalTime=0;
   ArrayList<Process>srtnSequence=new ArrayList<>();

Process process3;
    @Override
    public void execution() {
         int arrivalTime=0;
        int timeUnit=1;
         int i=0;
         int turnAroundTime=0;
    int remainingTime=0;
    int burstTime=0;
    int waitingTime=0;
         processDetails.sort((p1, p2) ->
    Integer.compare(p1.arrivalTime, p2.arrivalTime)

);

int j=0;
int completedProcessIndicator=0;
System.out.println("cpi: "+completedProcessIndicator+" ps: "+processDetails.size());

ArrayList<Process> completedProcess=new ArrayList<>();
while(completedProcessIndicator!=processDetails.size())
{
    System.out.println("cpi: "+completedProcessIndicator);
    System.out.println("process details: "+processDetails);
    System.out.println("completed process size: "+completedProcess.size()+"and processdetails: "+processDetails.size());
    processDetails.removeAll(completedProcess);
    Iterator <Process> iterator=processDetails.iterator();
    // System.out.println("enterd in loop");
while(iterator.hasNext())

    {
        // System.out.println("entered here");

      Process process=iterator.next();
        if(i==0)
        {
            
            arrivalTime=process.arrivalTime;
            int firstProcessArrivalTime=process.arrivalTime;
            burstTime=process.burstTime;

            for(Process process1:processDetails)
            {
                if(burstTime>process1.burstTime && process.arrivalTime<=firstProcessArrivalTime)
                {
                    burstTime=process1.burstTime;
                    process=process1;
                }
            }
            remainingTime=burstTime-timeUnit;
             if(remainingTime==0)
            {
                completedProcessIndicator++;
                completedProcess.add(process);
  System.out.println("hey this process completed at ct: "+arrivalTime+"id: "+process.pid+" and cl size: "+completedProcess);
            }
            process.burstTime=remainingTime;
            i++;
            remainingProcess.add(process);

            // removeProcess.add(process);
         
            firstArrivalTime=process.arrivalTime;
            turnAroundTime=remainingTime-process.arrivalTime;
                //  System.out.println("hey the process executed is: "+process.pid);  
                 processNo.add(process.pid);
                 srtnSequence.add(process);
                 
                  arrivalTime++;
             

            
        }else 
        {
            

            if(process.arrivalTime<=arrivalTime)
            {
                burstTime=process.burstTime;
                  for(Process process1:processDetails)
            {
                if(burstTime>process1.burstTime && process1.arrivalTime<=arrivalTime && !completedProcess.contains(process1))
                {
                    burstTime=process1.burstTime;
                    process=process1;
                }
            }
            remainingTime=burstTime-timeUnit;
            if(remainingTime==0)
            {
                completedProcessIndicator++;
                completedProcess.add(process);
  System.out.println("hey this process completed at ct: "+arrivalTime+"id: "+process.pid+" and cl size: "+completedProcess);
            }
            process.burstTime=remainingTime;
            // i++;
            turnAroundTime=remainingTime-process.arrivalTime;
                //  System.out.println("hey the process executed is: "+process.pid);  
                 processNo.add(process.pid);
                 srtnSequence.add(process);
                 if(!remainingProcess.contains(process))
                 {
                remainingProcess.add(process);
                  }
                   arrivalTime++;
                //   process3=process;
               
            }else 
            {
                
                if(!remainingProcess.isEmpty() )
                {
                      remainingProcess.sort((p1, p2) ->
    Integer.compare(p1.burstTime, p2.burstTime)

);

                    
                }
                 Process process2=null;
                if(!remainingProcess.isEmpty())
            
            {        process2=remainingProcess.get(0);
            
                                 }                     burstTime=process2.burstTime;
                      remainingTime=burstTime-timeUnit;
                      if(remainingTime==0)
            {
                completedProcessIndicator++;
                completedProcess.add(process2);
                System.out.println("hey this process completed at ct: "+arrivalTime+"id: "+process2.pid+" and cl size: "+completedProcess);
                remainingProcess.remove(process2);

            }


                

            //     burstTime=process3.burstTime;
            //     remainingTime=burstTime-timeUnit;
             process2.burstTime=remainingTime;
                turnAroundTime=remainingTime-process2.arrivalTime;
            //     //  System.out.println("hey the process executed is: "+process.pid);  
                  processNo.add(process2.pid);
                  srtnSequence.add(process2);
            //       processDetails.remove(process);
               arrivalTime++;
                  
                
            }
        }
        waitingTime=turnAroundTime-burstTime;
        tat.add(turnAroundTime);
wt.add(waitingTime);
        
        burstTimeAl.add(arrivalTime);


    }
}
     Double totalWt=0.0;
    for(int  num:wt)
    {
        totalWt=totalWt+num;
        
    }
    avgWaitingTime=totalWt/wt.size();
    // ganttChart();
     CommonFunctionalities commonFunctionalities=new CommonFunctionalities(srtnSequence,tat,wt,processNo,burstTimeAl,firstArrivalTime,avgWaitingTime);
    commonFunctionalities.ganttChart();
    

}
}
