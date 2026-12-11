import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        
        while (t-- > 0) {
            int M = scanner.nextInt();
            int x = scanner.nextInt();
            int y = scanner.nextInt();

            int[] copHouses = new int[M];
            for (int i = 0; i < M; i++) {
                copHouses[i] = scanner.nextInt();
            }

            // Boolean array to track safe houses (1 to 100)
            boolean[] safeHouses = new boolean[100]; 
            Arrays.fill(safeHouses, true);

            int maxDistance = x * y;

            for (int copHouse : copHouses) {
                // Determine the range of houses the cop can reach
                int startHouse = Math.max(1, copHouse - maxDistance);
                int endHouse = Math.min(100, copHouse + maxDistance);
                
                // Mark these houses as unsafe (false)
                for (int j = startHouse; j <= endHouse; j++) {
                    safeHouses[j - 1] = false; 
                }
            }

            // Count the remaining safe houses
            int countSafeHouses = 0;
            for (boolean isSafe : safeHouses) {
                if (isSafe) {
                    countSafeHouses++;
                }
            }

            System.out.println(countSafeHouses);
        }
        
        scanner.close();
    }
}