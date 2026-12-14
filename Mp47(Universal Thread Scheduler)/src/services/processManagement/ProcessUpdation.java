package services.processManagement;

import java.util.ArrayList;
import java.util.Scanner;

public class ProcessUpdation
{
    ProcessCreation processCreation;
    Scanner sc;
    // Process process=new Process();
   
    public ProcessUpdation(ProcessCreation processCreation,Scanner sc)
    {
        this.processCreation=processCreation;
        this.sc=sc;
        

    }
    
    public void updateProcess()
    {
        Process updateProcess;
         int arrivalTime;
    String processName;
    int burstTime;
    int priority;
    String  pidInput;
    String processId;
        ArrayList <Process> processDetails=new ArrayList<>();
        int choice;
        int pid=0;

        processDetails=processCreation.processTable(true);
        
        int updatePid;
   while(true)
   {
     updateProcess=new Process();
    System.out.print("Enter the Process id to update: ");
    
        pidInput=sc.nextLine();
   
    updatePid = Integer.parseInt(pidInput.substring(1));
    System.out.println("update pid: "+updatePid);
    
      for(Process p:processDetails)
    {
        if(p.pid==updatePid)
        {
             processName=p.processName;
        arrivalTime=p.arrivalTime;
        burstTime=p.burstTime;
        priority=p.priority;
        pid=p.pid;
        processId="P"+pid;

         updateProcess.processName=processName;
    updateProcess.priority=priority;
    updateProcess.arrivalTime=arrivalTime;
    updateProcess.burstTime=burstTime;
    updateProcess.pid=pid;
    processDetails.remove(p);

        break;

        }
       
        

    }
    
   

    while(true)
    {        System.out.println("Select the field to update");
     

        System.out.println("1.Arrival Time\n2.Burst Time\n3.Priority\n4.Process name\n5.Exit\n");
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
            int updatedArrivalTime=0;
         while(true)
         {
            System.out.print("Updated Arrival Time for "+pidInput+" :");
            try {
                updatedArrivalTime=sc.nextInt();
                sc.nextLine();
            } catch (Exception e) {
                System.out.println("Invalid Input");
                sc.nextLine();
                continue;
            }
            break;
        }
        updateProcess.arrivalTime=updatedArrivalTime;
       
             
               

        }else if(choice==2)
        {
            System.out.print("\nUpdated Burst Time for "+pidInput+" :");
                int updatedBurstTime=0;
         while(true)
         {
           
            try {
                updatedBurstTime=sc.nextInt();
                sc.nextLine();
            } catch (Exception e) {
                System.out.println("Invalid Input");
                sc.nextLine();
                continue;
            }
            break;
        }
        updateProcess.burstTime=updatedBurstTime;
        //  processDetails.add(updateProcess);
        }else if(choice==3)
        {
             System.out.print("\nUpdated Priority for "+pidInput+" :");
                 int updatedPriority=0;
         while(true)
         {
           
            try {
             updatedPriority=sc.nextInt();
             sc.nextLine();
            } catch (Exception e) {
                System.out.println("Invalid Input");
                sc.nextLine();
                continue;
            }
            break;
        }
        updateProcess.priority=updatedPriority;
        //  processDetails.add(updateProcess);

        }else if(choice==4)
        {
 System.out.print("\nUpdated Process name for "+pidInput+" :");
    String updateProcessName;
        
           
           updateProcessName=sc.nextLine();
           updateProcess.processName=updateProcessName;
            // processDetails.add(updateProcess);
            
        
        }else if(choice==5)
        {
             processDetails.add(updateProcess);
            return ;
        }else 
        {
            System.out.println("Invalid choice");
            sc.nextLine();
            continue;
        }
    }
   }    
        

    }
    
}