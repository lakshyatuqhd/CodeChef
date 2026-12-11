
import java.util.*;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int p = sc.nextInt();
            int x = sc.nextInt();
            int y = sc.nextInt();

            int sum = 0;

            for (int i = 1; i <= n; i++) {
                int a = sc.nextInt();

                if (i <= p) {
                    if (a == 0) {
                        sum += x;
                    } else {
                        sum += y;
                    }
                }
            }

            System.out.println(sum);
        }
    }
}
