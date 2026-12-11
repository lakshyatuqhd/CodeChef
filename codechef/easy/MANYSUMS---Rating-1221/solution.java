import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner scanner = new Scanner(System.in);{
		    int t = scanner.nextInt();
            while (t-- > 0) {
                long n = scanner.nextLong();
                long sum = (n * (n + 1)) / 2;
                
                if (sum % 2 != 0) {
                    System.out.println(n - 1);
                } else 
                    System.out.println(n);
                }
		}   
		}

	}

