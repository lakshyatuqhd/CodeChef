# BALLOON - Rating 1217

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T05:15:08.595Z  

```java
import java.util.*;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int m = sc.nextInt();
            int k = sc.nextInt();

            int[] a = new int[n];
            int totalPassed = 0;
            boolean firstMPassed = true;

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
                if (a[i] == 1) {
                    totalPassed++;
                } else {
                    if (i < m) {
                        firstMPassed = false;
                    }
                }
            }

            if (totalPassed == n) {
                System.out.println(100);
            } else if (firstMPassed) {
                System.out.println(k);
            } else {
                System.out.println(0);
            }
        }
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/BALLOON)