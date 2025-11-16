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
    
}
