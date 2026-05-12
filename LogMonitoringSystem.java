// Experiment 10: Log Monitoring System with Incident Management
import java.util.*;

public class LogMonitoringSystem {
    static int failedLoginCount = 0;
    static List<Incident> incidentList = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    // ================= INCIDENT CLASS =================
    static class Incident {
        String message;
        String severity;
        Date timestamp;
        Incident(String message, String severity) {
            this.message = message;
            this.severity = severity;
            this.timestamp = new Date();
        }
        void displayIncident() {
            System.out.println("------------------------------------------------");
            System.out.println("Incident ID : " + timestamp.getTime());
            System.out.println("Severity       : " + severity);
            System.out.println("Message         : " + message);
            System.out.println("Time          : " + timestamp);
            System.out.println("------------------------------------------------");
        }
    }
    // ================= LOG MONITORING FUNCTION =================
    static void monitorLog(String logEntry) {
        System.out.println("Log Received: " + logEntry);
        if (logEntry.contains("FAILED_LOGIN")) {
            failedLoginCount++;
            if (failedLoginCount >= 3) {
                Incident incident = new Incident("Multiple Failed Login Attempts Detected", "HIGH");
                incident.displayIncident();
                incidentList.add(incident);
                failedLoginCount = 0;
            }
        } else if (logEntry.contains("CRITICAL")) {
            Incident incident = new Incident("Critical System Failure Detected", "CRITICAL");
            incident.displayIncident();
            incidentList.add(incident);
        } else {
            System.out.println("Log recorded successfully.");
        }
    }
    // ================= VIEW INCIDENT HISTORY =================
    static void viewIncidents() {
        if (incidentList.isEmpty()) {
            System.out.println("No incidents recorded.");
        } else {
            System.out.println("\n===== INCIDENT HISTORY =====");
            for (Incident incident : incidentList) {
                incident.displayIncident();
            }
        }
    }
    // ================= MAIN METHOD =================
    public static void main(String[] args) {
        int choice = 0;
        do {
            System.out.println("\n===== CLOUD LOG MONITORING MENU =====");
            System.out.println("1. Enter Log");
            System.out.println("2. View Incident History");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            if (sc.hasNextInt()) {
                choice = sc.nextInt();
                sc.nextLine(); // clear buffer
                switch (choice) {
                    case 1:
                        System.out.print("Enter Log Message: ");
                        String logInput = sc.nextLine();
                        monitorLog(logInput);
                        break;
                    case 2:
                        viewIncidents();
                        break;
                    case 3:
                        System.out.println("Exiting System...");
                        break;
                    default:
                        System.out.println("Invalid choice! Please enter 1, 2 or 3.");
                }
            } else {
                System.out.println("Invalid input! Please enter a number.");
                sc.next(); // clear wrong input
            }
        } while (choice != 3);
        sc.close();
    }
}
