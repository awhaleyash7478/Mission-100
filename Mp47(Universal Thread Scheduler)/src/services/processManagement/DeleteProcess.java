package services.processManagement;

import java.util.*;

public class DeleteProcess {

    Scanner sc;
    ProcessCreation processCreation;
     ArrayList <Process> processDetails=new ArrayList<>();
    public DeleteProcess(Scanner sc,ProcessCreation processCreation)
    {
        this.sc=sc;
        this.processCreation=processCreation;
         processDetails=processCreation.processTable(true);
    }
    public void deleteProceeById()
    {
        
      

       
        String  pidInput;
        int deletePid;
        while(true)
   {
    
    System.out.print("Enter the Process id to delete: ");
    
        pidInput=sc.nextLine();
   
    deletePid = Integer.parseInt(pidInput.substring(1));
    System.out.println("update pid: "+deletePid);
    
      for(Process p:processDetails)
    {
        if(p.pid==deletePid)
        {
                  
    processDetails.remove(p);

        break;

        }


    }
    System.out.println("1.Delete another    2.Main menu");
    int choice=0;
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
        continue;
    }else if(choice==2)
    {
        return ;
    }else 
    {
        System.out.println("Invalid choice");
        sc.nextLine();
        continue;
    }
}
    }
    public void deleteAllProcess()
    {
        processDetails.removeAll(processDetails);
        return ;
    
    }
}
