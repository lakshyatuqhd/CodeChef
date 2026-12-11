
import java.util.*;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();
        int k = sc.nextInt();

        int count = 0;

        for (int i = 0; i < n; i++) {
            int sum = 0;

            for (int j = 0; j < k; j++) {
                sum += sc.nextInt();
            }

            int q = sc.nextInt();

            if (sum >= m && q <= 10) {
                count++;
            }
        }

        System.out.println(count);
    }
}
