# MAGDOORS - Rating 1355

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Magical Doors

Chef wants to cross a hallway of $N$ doors. These $N$ doors are represented as a string. Each door is initially either open or close, represented by $1$ or $0$ respectively. Chef is required to go through all the doors one by one in the order that they appear, starting from the leftmost door and moving only rightwards at each step.

To make the journey easier, Chef has a magic wand, using which Chef can flip the status of all the doors at once. Determine the minimum number of times Chef has to use this wand to cross the hallway of doors.

For example, the doors are $10011$. Chef will start from the left and enter the first door. After passing through that door, the magic wand is waved. This flips the string to $01100$. Now Chef passes through the next two doors in one go. Again, just before reaching the 4th door, the magic wand is waved. Now that the string is in its original state, Chef passes through the last two doors as well. The minimum number of times the magic wand needed to be used here was $2$.

### Input Format
- First line will contain $T$, number of testcases. Then the testcases follow.
- Each testcase contains of a single string $S$, representing the doors as given in the problem.
### Output Format

For each test case, print a single line containing one integer denoting the minimum number of times the magic wand needs to be used.

### Constraints
- $1 \leq T \leq 10^5$
- $1 \leq |S| \leq 10^5$
- Sum of $|S|$ over all test cases $\leq 2 \cdot 10^6$
### Sample 1:
Input
Output

```
3
111
010
10011
```

```
0
3
2
```

### Explanation:
- Test Case $1$: Since all the doors are already open, Chef doesn't need to use the magic wand at all.
- Test Case $2$: Chef will use the wand the first time to open door $1$. This operation makes the string "101". Chef again needs to use the wand to open door $2$, and then one last time to open door $3$. In total, Chef used the wand $3$ times.
- Testcase $3$: As explained in the problem statement above.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T05:50:47.743Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine());
        
        while (t-- > 0) {
            String s = br.readLine();
            int ans = 0;
            char currentState = '1'; // We need the first door to be '1' (open) initially
            
            for (int i = 0; i < s.length(); i++) {
                // If the current door doesn't match what we need
                if (s.charAt(i) != currentState) {
                    ans++; // We must use the magic wand
                    // Toggle the target state ('0' becomes '1', '1' becomes '0')
                    currentState = (currentState == '1') ? '0' : '1';
                }
            }
            System.out.println(ans);
        }
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/MAGDOORS)