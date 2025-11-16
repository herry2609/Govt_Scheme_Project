package Java_;

import java.util.Scanner;
import java.io.IOException;

public class Ujjwala implements Scheme {
    private Scanner sc = new Scanner(System.in);

    @Override
    public void showDetails() {
        System.out.println("=== Pradhan Mantri Ujjwala Yojana ===");
        System.out.println("Benefits: Free or subsidised LPG connection for women from Below Poverty Line households.");
        System.out.println("Eligibility: BPL households / low-income families (state norms vary).");
        System.out.println("How to Apply: Apply through distributor/CSC or ujjwala.gov.in");
        System.out.println("Documents: Aadhaar, Ration Card, Address proof.");
        System.out.println("--------------------------------------------------");
    }
    @Override
    public void registerAndApply() throws RegisterException {
        try {
            System.out.print("Enter Applicant (Woman) Name: ");
            String name = sc.nextLine().trim();
            System.out.print("Is your household BPL? (yes/no): ");
            String bpl = sc.nextLine().trim().toLowerCase();

            if (name.isEmpty()) throw new RegisterException("Name required.");
            if (!bpl.equals("yes") && !bpl.equals("no")) throw new RegisterException("Answer yes or no.");

            if (bpl.equals("yes")) {
                String d = "Name:" + name + ", BPL:YES, Eligible:YES";
                FileHandler.save("Ujjwala", d);
                System.out.println("✅ " + name + ", you are eligible for Ujjwala connection. Visit your LPG distributor or CSC.");
            } else {
                String d = "Name:" + name + ", BPL:NO, Eligible:NO";
                FileHandler.save("Ujjwala", d);
                System.out.println("❌ " + name + ", current program targets BPL households; check state variations.");
            }
        } catch (IOException ioe) {
            System.out.println("Error saving registration: " + ioe.getMessage());
        } finally {
            System.out.println("Returned to Ujjwala menu.");
        }
    }
}
