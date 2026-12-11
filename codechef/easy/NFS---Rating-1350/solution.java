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
                int u = scanner.nextInt();
                int v = scanner.nextInt();
                int a = scanner.nextInt();
                int s = scanner.nextInt();
                int f=(u*u)-(2*a*s);
                if(f<=(v*v)){
                    System.out.println("Yes");
                }else
                System.out.println("no");
	    }  }

	}
}
