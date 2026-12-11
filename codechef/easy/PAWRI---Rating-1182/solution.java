import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        Scanner scanner = new Scanner(System.in);
        
        // Check if there are any test cases to read
        if (!scanner.hasNextInt()) {
            return;
        }
        
        int t = scanner.nextInt();
        scanner.nextLine(); // Consume the newline character
        
        while (t-- > 0) {
            String s = scanner.nextLine();
            StringBuilder sb = new StringBuilder(s);
            
            // Traverse the string up to length - 5
            for (int i = 0; i <= sb.length() - 5; i++) {
                // Check if the substring of length 5 equals "party"
                if (sb.substring(i, i + 5).equals("party")) {
                    // Replace 't', 't', 'y' with 'w', 'r', 'i'
                    sb.setCharAt(i + 2, 'w');
                    sb.setCharAt(i + 3, 'r');
                    sb.setCharAt(i + 4, 'i');
                }
            }
            
            System.out.println(sb.toString());
        }
        
        scanner.close();
    }
}