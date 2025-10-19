package Java_;

import java.util.*;
import java.io.*;

public class PMAwas implements Scheme {
    private Scanner sc = new Scanner(System.in);

    @Override
    public void showDetails() {
        System.out.println("=== PMAY (Pradhan Mantri Awas Yojana) ===");
        System.out.println("Benefits: Subsidy on home loan interest & affordable housing support.");
        System.out.println("Eligibility: Economically Weaker Section (EWS), Low Income, Middle Income categories.");
        System.out.println("How to Apply: pmaymis.gov.in or local municipality/CSC.");
        System.out.println("Documents: Aadhaar, Income Proof, Land/Property documents, Bank details.");
        System.out.println("Contact: pmaymis.gov.in");
        System.out.println("--------------------------------------------------");
    }

    @Override
    public void registerAndApply() throws RegisterException {
        try {
            System.out.print("Enter Applicant Name: ");
            String name = sc.nextLine().trim();
            System.out.print("Enter Annual Family Income (INR): ");
            long income = Long.parseLong(sc.nextLine().trim());
            if (name.isEmpty()) throw new RegisterException("Name required.");
            if (income < 0) throw new RegisterException("Invalid income.");

            // Eligibility example
            if (income <= 300000) {
                String d = "Name:" + name + ", Income:" + income + ", Category: EWS/LIG/MIG, Eligible:YES";
                FileHandler.save("PMAY", d);
                System.out.println("✅ " + name + ", based on income you are eligible to apply for PMAY.");
            } else {
                String d = "Name:" + name + ", Income:" + income + ", Eligible:NO";
                FileHandler.save("PMAY", d);
                System.out.println("❌ " + name + ", your income exceeds typical EWS/LIG thresholds.");
            }
        } catch (NumberFormatException e) {
            throw new RegisterException("Invalid number: " + e.getMessage());
        } catch (IOException ioe) {
            System.out.println("Error saving registration: " + ioe.getMessage());
        } finally {
            System.out.println("Returned to PMAY menu.");
        }
    }
}