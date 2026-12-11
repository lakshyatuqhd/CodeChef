# CSTOCK - Rating 1045

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T05:11:11.731Z  

```java

import java.io.*;
import java.util.*;

class Codechef {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int t = Integer.parseInt(br.readLine());

        while (t-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());

            int w1 = Integer.parseInt(st.nextToken());
            int w2 = Integer.parseInt(st.nextToken());
            int x1 = Integer.parseInt(st.nextToken());
            int x2 = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());

            int diff = w2 - w1;

            if (diff >= x1 * m && diff <= x2 * m) {
                System.out.println(1);
            } else {
                System.out.println(0);
            }
        }
    }
}

```

---

[View on CodeChef](https://www.codechef.com/problems/CSTOCK)