import java.util.Scanner;

public class AttendanceManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== Attendance Management System =====");

        System.out.print("Enter total number of classes in semester: ");
        int totalClasses = sc.nextInt();

        System.out.print("Enter number of classes conducted so far: ");
        int conducted = sc.nextInt();

        System.out.print("Enter number of classes attended so far: ");
        int attended = sc.nextInt();

        System.out.print("Enter your desired (willing) attendance percentage: ");
        double desired = sc.nextDouble();

        double currentPercentage = (conducted == 0) ? 0.0 : ((double) attended / conducted) * 100;

        int remaining = totalClasses - conducted;
        
        
        double requiredAttendedDouble = (desired / 100.0) * totalClasses;
        int requiredAttended = (int) Math.ceil(requiredAttendedDouble); 

        int mustAttendRemaining = requiredAttended - attended;
        
        mustAttendRemaining = Math.max(0, mustAttendRemaining);

        int canSkip = remaining - mustAttendRemaining;
        
        canSkip = Math.max(0, canSkip);
        
        
        System.out.println("\n----- Attendance Report -----");
        System.out.printf("Current Attendance: *%.2f%%*\n", currentPercentage);
        System.out.println("Remaining Classes: " + remaining);
        
        int finalAttended = attended + (remaining - canSkip);
        double finalPercentage = ((double) finalAttended / totalClasses) * 100;

        if (canSkip > 0) {
            System.out.printf(" Good news! You can *skip %d* more classes and still maintain *%.2f%%* (which meets your %.2f%% goal).\n",
                        canSkip, finalPercentage, desired);
        } else {
            // Check if the current attendance is already below the minimum required
            if (currentPercentage < desired && remaining == 0) {
                 System.out.printf(" The semester is over. Your final attendance of *%.2f%%* is below your desired *%.2f%%*.\n",
                                   currentPercentage, desired);
            } else {
                 System.out.printf("⚠ You cannot skip any more classes if you want to maintain your desired attendance of *%.2f%%*.\n" +
                                   "You must attend all *%d* remaining classes to achieve *%.2f%%*.\n", 
                                   desired, remaining, finalPercentage);
            }
        }

        sc.close();
    }
}