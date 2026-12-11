import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
		if (!sc.hasNextInt()) return;
		int t = sc.nextInt();
		
		while (t-- > 0) {
			int n = sc.nextInt();
			int[] f = new int[n];
			for (int i = 0; i < n; i++) {
				f[i] = sc.nextInt();
			}
			
			int ans = 0;
			int left = 0;
			
			for (int i = 0; i < n; i++) {
				left += f[i];
				if (left == 0) {
					break;
				}
				left--;
				ans++;
			}
			
			// If we still have gasoline left after visiting all cars, 
			// we can travel further using that remaining fuel.
			ans += left;
			
			System.out.println(ans);
		}
		sc.close();
	}
}