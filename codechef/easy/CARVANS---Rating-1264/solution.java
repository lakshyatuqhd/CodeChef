import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;

class Codechef {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int t = Integer.parseInt(st.nextToken());
        StringBuilder sb = new StringBuilder();
        
        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine());
            st = new StringTokenizer(br.readLine());
            
            int maxCarsAtMaxSpeed = 0;
            int minSpeedSoFar = Integer.MAX_VALUE;
            
            for (int i = 0; i < n; i++) {
                int currentSpeed = Integer.parseInt(st.nextToken());
                
                // If the current car's speed is less than or equal to the 
                // minimum speed of the cars ahead, it moves at its max speed.
                if (currentSpeed <= minSpeedSoFar) {
                    maxCarsAtMaxSpeed++;
                    minSpeedSoFar = currentSpeed;
                }
            }
            sb.append(maxCarsAtMaxSpeed).append("\n");
        }
        System.out.print(sb);
    }
}