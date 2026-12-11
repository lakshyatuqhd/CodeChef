import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        Scanner scanner = new Scanner(System.in);
        
        if (!scanner.hasNextInt()) return;
        int t = scanner.nextInt();
        
        while (t-- > 0) {
            int n = scanner.nextInt();
            int[] freq = new int[101]; // Since 0 <= A_i <= 100
            
            for (int i = 0; i < n; i++) {
                int score = scanner.nextInt();
                freq[score]++;
            }
            
            int ans = 0;
            int countLessOrEqual = 0;
            
            // Iterate through all possible scores from 0 to 100
            for (int i = 0; i <= 100; i++) {
                countLessOrEqual += freq[i];
                // If students with score <= i is strictly greater than students with score > i
                if (countLessOrEqual > n - countLessOrEqual) {
                    ans += freq[i];
                }
            }
            
            System.out.println(ans);
        }
        
        scanner.close();
    }
}