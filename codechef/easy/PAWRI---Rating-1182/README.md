# PAWRI - Rating 1182

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Pawri Meme

Lately, Chef has been inspired by the "pawri" meme. Therefore, he decided to take a string $S$ and change each of its substrings that spells "party" to "pawri". Find the resulting string.

### Input
- The first line of the input contains a single integer $T$ denoting the number of test cases. The description of $T$ test cases follows.
- The first and only line of each test case contains a single string $S$.
### Output

For each test case, print a single line containing the string after it is modified by Chef.

### Constraints
- $1 \leq T \leq 10$
- $1 \leq |S| \leq 10^5$
- $S$ contains only lowercase English letters
### Sample 1:
Input
Output

```
3
part
partypartiparty
yemaihuyemericarhaiauryahapartyhorahihai
```

```
part
pawripartipawri
yemaihuyemericarhaiauryahapawrihorahihai
```

### Explanation:

 **Example case 1:**  There is no substring "party" in the original string.

 **Example case 2:**  The original string has $2$ substrings "party".

 **Example case 3:**  There is only a single substring "party" in the original string.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T05:48:35.242Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        Scanner scanner = new Scanner(System.in);
        
        // Check if there are any test cases to read
        if (!scanner.hasNextInt()) {
            return;
        }
        
        int t = scanner.nextInt();
        scanner.nextLine(); // Consume the newline character
        
        while (t-- > 0) {
            String s = scanner.nextLine();
            StringBuilder sb = new StringBuilder(s);
            
            // Traverse the string up to length - 5
            for (int i = 0; i <= sb.length() - 5; i++) {
                // Check if the substring of length 5 equals "party"
                if (sb.substring(i, i + 5).equals("party")) {
                    // Replace 't', 't', 'y' with 'w', 'r', 'i'
                    sb.setCharAt(i + 2, 'w');
                    sb.setCharAt(i + 3, 'r');
                    sb.setCharAt(i + 4, 'i');
                }
            }
            
            System.out.println(sb.toString());
        }
        
        scanner.close();
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/PAWRI)