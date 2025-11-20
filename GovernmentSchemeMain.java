import java.util.Scanner;
import Java_.*;

public class GovernmentSchemeMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Object[] schemes = {
            new PMKisan(),
            new PMAwas(),
            new JanDhan(),
            new Ujjwala()
        };
        String[] menu = {
            "PM-KISAN (Farmers Support)",
            "PMAY (Housing for All)",
            "Pradhan Mantri Jan Dhan (Banking Inclusion)",
            "Pradhan Mantri Ujjwala Yojana (LPG Connections)"
        };
        while (true) {
            System.out.println("\n=== Government Scheme Information & Registration System ===");
            for (int i = 0; i < menu.length; i++) {
                System.out.println((i+1) + ". " + menu[i]);
            }
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            String choiceStr = sc.nextLine().trim();
            int choice = -1;
            try {
                choice = Integer.parseInt(choiceStr);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                continue;
            }
            if (choice == 0) {
                System.out.println("Exiting. Thank you!");
                break;
            } else if (choice >= 1 && choice <= schemes.length) {
                int idx = choice - 1;
                Object obj = schemes[idx];
                if (obj instanceof PMKisan) {
                    ((PMKisan) obj).showDetails();
                } else if (obj instanceof PMAwas) {
                    ((PMAwas) obj).showDetails();
                } else if (obj instanceof JanDhan) {
                    ((JanDhan) obj).showDetails();
                } else if (obj instanceof Ujjwala) {
                    ((Ujjwala) obj).showDetails();
                } else {
                    System.out.println("Unknown scheme selected.");
                }
                System.out.println("Do you want to register/apply? (yes/no)");
                String apply = sc.nextLine().trim().toLowerCase();
                if (apply.equals("yes")) {
                    try {
                        if (obj instanceof PMKisan) {
                            ((PMKisan) obj).registerAndApply();
                        } else if (obj instanceof PMAwas) {
                            ((PMAwas) obj).registerAndApply();
                        } else if (obj instanceof JanDhan) {
                            ((JanDhan) obj).registerAndApply();
                        } else if (obj instanceof Ujjwala){
                            ((Ujjwala) obj).registerAndApply();
                        } else {
                            System.out.println("Cannot register: unknown scheme type.");
                        }
                    } catch (RegisterException rex) {
                        System.out.println("Registration failed: " + rex.getMessage());
                    }
                } else {
                    System.out.println("Returning to main menu.");
                }
            } else {
                System.out.println("Invalid choice. Try again.");
            }
        }
        sc.close();
    }
}