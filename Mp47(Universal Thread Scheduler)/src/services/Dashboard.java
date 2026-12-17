package services;

import java.util.Scanner;

import services.processManagement.DeleteProcess;
import services.processManagement.ProcessCreation;
import services.processManagement.ProcessUpdation;
import services.schedulingAlgo.AlgorithmSelection;

public class Dashboard {
    Scanner sc;

   ProcessCreation processCreation;
    public Dashboard(Scanner sc) {
        this.sc = sc;
        processCreation=new ProcessCreation(sc);


    }

    public void viewDashBoard() {

        while (true) {
            System.out.println("╔════════════════════════════════════════════════════════════╗");
            System.out.println("║                                                            ║");
            System.out.println("║                  UNIVERSAL CPU SCHEDULER                   ║");
            System.out.println("║                                                            ║");
            System.out.println("║              CPU SCHEDULING SIMULATION SYSTEM              ║");
            System.out.println("║                                                            ║");
            System.out.println("╠════════════════════════════════════════════════════════════╣");
            System.out.println("║                                                            ║");
            System.out.println("║   PROCESS MANAGEMENT                                       ║");
            System.out.println("║   1. Add Process Manually                                  ║");
            System.out.println("║   2. Generate Random Processes                             ║");
            System.out.println("║   3. View All Processes                                    ║");
            System.out.println("║   4. Update Process                                        ║");
            System.out.println("║   5. Delete Process                                        ║");
            System.out.println("║   6. Clear All Processes                                   ║");
            System.out.println("║                                                            ║");
            System.out.println("║   SCHEDULING OPERATIONS                                    ║");
            System.out.println("║   7. Select Scheduling Algorithm                           ║");
            System.out.println("║   8. Execute Selected Algorithm                            ║");
            System.out.println("║   9. Compare All Algorithms                                ║");
            System.out.println("║                                                            ║");
            System.out.println("║   ANALYSIS & REPORTS                                       ║");
            System.out.println("║  10. View Gantt Chart                                      ║");
            System.out.println("║  11. View Process Execution Details                        ║");
            System.out.println("║  12. View Performance Report                               ║");
            System.out.println("║  13. View Algorithm Comparison Report                      ║");
            System.out.println("║                                                            ║");
            System.out.println("║   SYSTEM                                                   ║");
            System.out.println("║  14. Configure Simulation Settings                         ║");
            System.out.println("║  15. Save Simulation                                       ║");
            System.out.println("║  16. Load Simulation                                       ║");
            System.out.println("║  17. Reset Simulation                                      ║");
            System.out.println("║  18. About & Help                                          ║");
            System.out.println("║  19. Exit                                                  ║");
            System.out.println("║                                                            ║");
            System.out.println("╚════════════════════════════════════════════════════════════╝");
  manageChoices();
        }
    }

    public void manageChoices() {
        int choice = 0;
        System.out.print("\nEnter your choice: ");
        try {
            choice = sc.nextInt();
            sc.nextLine();
        } catch (Exception e) {
            System.out.println("Pls enter the valid choice");
            sc.nextLine();
            return;
        }

        switch (choice) {
            case 1:
  processCreation.manualCreation();
                
                break;
            case 2:
                processCreation.randomCreation();
                break;
            case 3:
                processCreation.viewAllProcesses();
                break;
            case 4:
                new ProcessUpdation(processCreation,sc).updateProcess();
                break;
            case 5:
                new DeleteProcess(sc,processCreation).deleteProceeById();
                break;
            case 6:
                new DeleteProcess(sc, processCreation).deleteAllProcess();
                System.out.println(" All Processes Deleted Successfully");
                break;
            case 7:
                new AlgorithmSelection(sc,processCreation).selectAlgo();
                break;
        
            default:
                System.out.println("Invalid choice");
                return ;
        }

    }

}
