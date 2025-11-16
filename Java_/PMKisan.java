package Java_;

import java.util.*;
import java.io.*;

public class PMKisan implements Scheme {
    private Scanner sc = new Scanner(System.in);
    public void showDetails(){
        System.out.println("PM-Kisan (Pradhan Mantri Kisan Yojana Nidhi)");
        System.out.println("Benefits: ₹6,000 per year income support (delivered in installments).");
        System.out.println("Eligibility: Land-owning farmers (small & marginal). Usually up to ~2 hectares (varies).");
        System.out.println("How to Apply: Through Common Service Centre (CSC) or pmkisan.gov.in");
        System.out.println("Documents: Aadhaar, Land Records, Bank Passbook");
        System.out.println("Contact: pmkisan.gov.in | Helpline: 155261");
        System.out.println("--------------------------------------------------");
    }
    public void registerAndApply() throws RegisterException {
        try {
            System.out.print("Enter Farmer Name: ");
            String name = sc.nextLine().trim();
            System.out.print("Enter Land Area (in hectares): ");
            double land = Double.parseDouble(sc.nextLine().trim());

            if (name.isEmpty()) throw new RegisterException("Name cannot be empty.");
            if (land <= 0) throw new RegisterException("Land area must be > 0.");

            // simple eligibility rule
            if (land <= 2.5) {
                String detail = "Farmer:" + name + ", Land:" + land + " ha, Eligible: YES";
                FileHandler.save("PM-KISAN", detail);
                System.out.println(name + ", you are likely eligible for PM-KISAN.");
            } else {
                String detail = "Farmer:" + name + ", Land:" + land + " ha, Eligible: NO";
                FileHandler.save("PM-KISAN", detail);
                System.out.println(name + ", you are NOT eligible under the small/marginal threshold.");
            }
        } catch (NumberFormatException e) {
            throw new RegisterException("Invalid numeric input. " + e.getMessage());
        } catch (IOException ioe) {
            System.out.println("Error saving registration: " + ioe.getMessage());
        } finally {
            System.out.println("Returned to PM-KISAN menu.");
        }
    }
}