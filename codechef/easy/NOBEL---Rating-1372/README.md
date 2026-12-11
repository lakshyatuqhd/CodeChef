# NOBEL - Rating 1372

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Nobel Prize

The growth of Computer Science has forced the scientific community to award Nobel Prize in CS starting from this year.

Chef knows that the Nobel community is going to award the prize to that person whose research is different from others (ie. no other researcher should work on the same topic). If there are multiple such people, who work on unique topics, then they will all share the prize. It might also happen that no one wins this time.

Chef also knows the $N$ researchers which the community who will be considered for the prize, and the topics in which each of them work.

In total the CS field can be divided into $M$ broad topics. Given the topics in which each of the $N$ researchers are working on, in the form of an array $A$, and given that Chef can master any topic instantly, find whether he can win the prize. That is, can the Chef choose to work on some topic which will guarantee that he will win the prize? Chef doesn't mind sharing the prize with others.

### Input Format
- First line will contain $T$, number of testcases. Then the testcases follow.
- Each testcase contains of two lines of input.
- First line contains two space separated integers $N$, $M$, number of researchers excluding Chef and total number of fields respectively.
- Second line contains $N$ space separated integers $A_1, A_2, \ldots A_N$, research topic of the researchers.
### Output Format

For each testcase, output in a single line answer, "Yes" if Chef can win the prize and "No" if not.

You may print each character of each string in uppercase or lowercase (for example, the strings "yEs", "yes", "Yes" and "YES" will all be treated as identical).

### Constraints
- $1 \leq N, M \leq 10^5$
- $1 \leq A_i \leq M$
- Sum of $N$ over all tests is at most $10^6$
- Sum of $M$ over all tests is at most $10^6$
### Sample 1:
Input
Output

```
3
4 4
1 2 3 4
5 4
4 2 1 1 1
4 4
4 4 4 4
```

```
No
Yes
Yes
```

### Explanation:

 **TestCase 1:**  Since all the $4$ available topics have been taken up, Chef can't choose a distinct topic and hence can't win the prize. No one will win the prize this year.

 **TestCase 2:**  Since only $3$ distinct topics out of the $4$ available have been taken up, Chef can choose the remaining one, i.e, topic $3$ to win the prize jointly with the first and the second researcher.

 **TestCase 3:**  Since only $1$ distinct topic out of the $4$ available has been taken up, Chef can choose any of the remaining ones to win the prize.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T05:46:10.445Z  

```java
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
import java.util.HashSet;

class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        
        String line = br.readLine();
        if (line == null) return;
        int t = Integer.parseInt(line.trim());
        
        StringBuilder sb = new StringBuilder();
        
        while (t-- > 0) {
            st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());
            
            st = new StringTokenizer(br.readLine());
            HashSet<Integer> topics = new HashSet<>();
            for (int i = 0; i < n; i++) {
                topics.add(Integer.parseInt(st.nextToken()));
            }
            
            // If the number of unique topics is less than M, Chef can choose a missing topic
            if (topics.size() < m) {
                sb.append("Yes\n");
            } else {
                sb.append("No\n");
            }
        }
        System.out.print(sb);
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/NOBEL)