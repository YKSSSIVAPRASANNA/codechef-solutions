# Bulb Switcher

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

There are `n` bulbs that are initially off. You first turn on all the bulbs, then you turn off every second bulb.

On the third round, you toggle every third bulb (turning on if it's off or turning off if it's on). For the `ith` round, you toggle every `i` bulb. For the `nth` round, you only toggle the last bulb.

Return *the number of bulbs that are on after `n` rounds*.

 

Original
Java
 **Example 1:** 

```
Input: n = 3
Output: 1
Explanation: At first, the three bulbs are [off, off, off].
After the first round, the three bulbs are [on, on, on].
After the second round, the three bulbs are [on, off, on].
After the third round, the three bulbs are [on, off, off]. 
So you should return 1 because there is only one bulb is on.
```

 **Example 2:** 

```
Input: n = 0
Output: 0

```

 **Example 3:** 

```
Input: n = 1
Output: 1

```

 

 **Constraints:** 

- `0 <= n <= 109`

## Solution

**Language:** Java  
**Runtime:** 135 ms (beats 1.48%)  
**Memory:** 41.6 MB (beats 29.78%)  
**Submitted:** 2026-12-24T17:40:55.643Z  

```java
class Solution {
    public int bulbSwitch(int n) {
        //if(n == 1){return 1;}
         int count = 0;
        // for (int i = 1; i < n; i++){
        //     for(int j = i+1; j <= n; j++)
        //     if(i*j==n){
        //         count++;
        //     }
        
        for(long i = 1; i <= n; i++){
            if(i*i <= n)
                count++;
            }
            return count;
        }
    }

```

---

[View on LeetCode](https://leetcode.com/problems/bulb-switcher/)