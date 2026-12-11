import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        Scanner sc = new Scanner(System.in);
        
        if (sc.hasNextInt()) {
            int t = sc.nextInt();
            while (t-- > 0) {
                int n = sc.nextInt();
                long k = sc.nextLong();
                
                long sum = 0;
                for (int i = 0; i < n; i++) {
                    sum += sc.nextLong();
                }
                
                // The answer is simply the remainder of the total sum divided by K
                System.out.println(sum % k);
            }
        }
        sc.close();
    }
}