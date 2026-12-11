import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine());
        
        while (t-- > 0) {
            String s = br.readLine();
            int ans = 0;
            char currentState = '1'; // We need the first door to be '1' (open) initially
            
            for (int i = 0; i < s.length(); i++) {
                // If the current door doesn't match what we need
                if (s.charAt(i) != currentState) {
                    ans++; // We must use the magic wand
                    // Toggle the target state ('0' becomes '1', '1' becomes '0')
                    currentState = (currentState == '1') ? '0' : '1';
                }
            }
            System.out.println(ans);
        }
    }
}