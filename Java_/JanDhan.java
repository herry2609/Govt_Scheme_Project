package Java_;

import java.util.*;
import java.io.IOException;

public class JanDhan implements Scheme {
    private Scanner sc = new Scanner(System.in);
    @Override
    public void showDetails() {
        System.out.println("=== Pradhan Mantri Jan Dhan Yojana ===");
        System.out.println("Benefits: Access to bank account, RuPay card, deposit insurance, direct benefit transfer.");
        System.out.println("Eligibility: Any resident without an active bank account.");
        System.out.println("How to Apply: Visit nearest bank branch/CSC with ID and address proof.");
        System.out.println("Documents: Aadhaar / any ID, address proof.");
        System.out.println("Contact: jan-dhan.gov.in");
        System.out.println("--------------------------------------------------");
    }
    @Override
    public void registerAndApply() throws RegisterException {
        try {
            System.out.print("Enter Applicant Name: ");
            String name = sc.nextLine().trim();
            System.out.print("Do you already have a bank account? (yes/no): ");
            String has = sc.nextLine().trim().toLowerCase();

            if (name.isEmpty()) throw new RegisterException("Name required.");
            if (!has.equals("yes") && !has.equals("no")) throw new RegisterException("Please answer yes or no.");

            if (has.equals("no")) {
                String d = "Name:" + name + ", NeedAccount:YES";
                FileHandler.save("JanDhan", d);
                System.out.println(name + ", visit any bank branch or CSC with Aadhaar to open a Jan Dhan account.");
            } else {
                String d = "Name:" + name + ", AlreadyHasAccount:YES";
                FileHandler.save("JanDhan", d);
                System.out.println("You already have a bank account. Jan Dhan not necessary unless you need Jan Dhan benefits.");
            }
        } catch (IOException ioe) {
            System.out.println("Error saving registration: " + ioe.getMessage());
        } finally {
            System.out.println("Returned to Jan Dhan menu.");
        }
    }
}