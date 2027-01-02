# Second Largest Digit in a String

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an alphanumeric string `s`, return *the **second largest** numerical digit that appears in* `s` *, or* `-1` *if it does not exist*.

An **alphanumeric** string is a string consisting of lowercase English letters and digits.

 

Original
Java
 **Example 1:** 

```
Input: s = "dfa12321afd"
Output: 2
Explanation: The digits that appear in s are [1, 2, 3]. The second largest digit is 2.

```

 **Example 2:** 

```
Input: s = "abc1111"
Output: -1
Explanation: The digits that appear in s are [1]. There is no second largest digit. 

```

 

 **Constraints:** 

- `1 <= s.length <= 500`
- `s` consists of only lowercase English letters and digits.

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 82.64%)  
**Memory:** 43.5 MB (beats 10.16%)  
**Submitted:** 2027-01-02T17:10:18.557Z  

```java
class Solution {
    public int secondHighest(String s) {
        int f = -1, se = -1;
        char[] ca = s.toCharArray();
        for(char c : ca){
            if(c >= '0' && c <= '9'){
                int d = c - '0';
                if(d > f){
                    se = f;
                    f = d;
                }else if(d < f && d > se){
                    se = d;
                }
            }
        }
        return se;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/second-largest-digit-in-a-string/)