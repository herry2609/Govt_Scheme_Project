package Java_;

import java.io.*;
import java.time.LocalDateTime;
public class FileHandler {
    private static final String FILENAME = "Register.txt";
    // Append a line to file ,with basic timestamp
    public static void save(String schemeName,String Details) throws IOException{
        FileWriter f = null;
        try {
            f = new FileWriter(FILENAME, true);
            BufferedWriter b = new BufferedWriter(f);
            PrintWriter p = new PrintWriter(b);
            LocalDateTime now = LocalDateTime.now();
            p.println("Scheme Name: " + schemeName);
            p.println("Details: " + Details);
            p.println("Registered At: " + now.toString());
            p.println("--------------------------------------------------");
            p.close();
        } finally {
            if (f != null) {
                f.close();
            }
        }
    }    
}