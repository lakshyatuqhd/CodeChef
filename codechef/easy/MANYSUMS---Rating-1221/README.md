# MANYSUMS - Rating 1221

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T05:08:09.386Z  

```java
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
                long n = scanner.nextLong();
                long sum = (n * (n + 1)) / 2;
                
                if (sum % 2 != 0) {
                    System.out.println(n - 1);
                } else 
                    System.out.println(n);
                }
		}   
		}

	}


```

---

[View on CodeChef](https://www.codechef.com/problems/MANYSUMS)