import java.util.*;
import java.io.*;

class Codechef
{
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st = null;

    static String nextToken() throws IOException {
        while (st == null || !st.hasMoreTokens()) {
            String line = br.readLine();
            if (line == null) return null;
            st = new StringTokenizer(line);
        }
        return st.nextToken();
    }

    public static void main (String[] args) throws java.lang.Exception
    {
        String tStr = nextToken();
        if (tStr == null) return;
        int T = Integer.parseInt(tStr);

        StringBuilder out = new StringBuilder();

        while (T-- > 0) {
            int S = Integer.parseInt(nextToken());
            long[] intro = new long[S];
            long totalTime = 0;
            
            // Read intro durations for each season
            for (int i = 0; i < S; i++) {
                intro[i] = Long.parseLong(nextToken());
                totalTime += intro[i]; // Add intro watched in the first episode of each season
            }
            
            // Read episodes for each season
            for (int i = 0; i < S; i++) {
                int E = Integer.parseInt(nextToken());
                for (int j = 0; j < E; j++) {
                    long duration = Long.parseLong(nextToken());
                    totalTime += (duration - intro[i]);
                }
            }
            
            out.append(totalTime).append("\n");
        }
        System.out.print(out);
    }
}