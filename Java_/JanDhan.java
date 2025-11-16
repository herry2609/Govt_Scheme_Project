import java.util.Scanner;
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

}