package services.schedulingAlgo;

import java.util.ArrayList;
import services.processManagement.Process;

public class CommonFunctionalities {
    ArrayList<Process>processDetails=new ArrayList<>();
    ArrayList<Integer> tat=new ArrayList<>();
    ArrayList<Integer>wt=new ArrayList<>();
    ArrayList<Integer>burstTimeAl=new ArrayList<>();
    Double avgWaitingTime;
    int arrivalTime;
    ArrayList<Integer>processNo=new ArrayList<>();
    int flag;

    public CommonFunctionalities(ArrayList<Process> processDetails,ArrayList <Integer> tat,ArrayList<Integer>wt,ArrayList<Integer>processNo,ArrayList<Integer>burstTimeAl,int arrivalTime,Double avgWaitingTime)
    {
        this.arrivalTime=arrivalTime;
        this.processDetails=processDetails;
        this.tat=tat;
        this.wt=wt;
        this.processNo=processNo;
        // this.arrivalTime=arrivalTime;
        this.burstTimeAl=burstTimeAl;
        this.avgWaitingTime=avgWaitingTime;
        this.flag=flag;
        

    }

    public void finalTable() {

        int completionTime, turnAroundTime, waitingTime;
        // burstTimeAl.remove(0);

        System.out.printf("%-8s %-12s %-8s %-8s %-8s %-8s %-8s%n",
                "PID", "Name", "AT", "BT", "CT", "TAT", "WT");

        System.out.println("----------------------------------------------------------------");

        // for(int i=0;i<=processDetails.size();i++)
        // {
        // completionTime=burstTimeAl.get(i);

        // turnAroundTime=tat.get(i);
        // waitingTime=wt.get(i);
//  ArrayList<Process>decideArrayList=new ArrayList<>();
        int i = 0;
//         if(flag==1)
//         {
//        decideArrayList=processDetails;
        
//         }else if(flag==2)
//         {
// decideArrayList=sjfSequence;
//         }
        for (Process p : processDetails) {

            completionTime = burstTimeAl.get(i);
           
            turnAroundTime = tat.get(i);
            waitingTime = wt.get(i);
            i++;

            String pid = "P" + p.pid;

            System.out.printf("%-8s %-12s %-8d %-8d %-8d %-8d %-8d%n",
                    pid,
                    p.processName,
                    p.arrivalTime,
                    p.burstTime,
                    completionTime,
                    turnAroundTime,
                    waitingTime);

        }

        System.out.println("\nAverage waiting time: " + avgWaitingTime);
        // }

    }

    public void ganttChart() {

        System.out.println("\n       GANTT CHART");
        System.out.println("-----------------------------");
        for (int i = 0; i < processDetails.size(); i++) {
            System.out.print("| ");
            System.out.print("P" + processNo.get(i) + " ");

        }
        System.out.print("| ");
        System.out.println("\n-----------------------------");
        System.out.print(arrivalTime + "   ");

        for (int burstTime : burstTimeAl) {

            System.out.print(burstTime + "   ");

        }
        System.out.println();
        finalTable();

    }

}
