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
**Runtime:** 8 ms (beats 6.53%)  
**Memory:** 43.9 MB (beats 6.75%)  
**Submitted:** 2027-01-02T11:41:32.976Z  

```java
class Solution {
    public int secondHighest(String s) {
       
        List<Integer>arr = new ArrayList<>();
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)>='0' && s.charAt(i)<='9'){
               int num = s.charAt(i)-'0';
               arr.add(num);
                }
        }
         Collections.sort(arr);
        for(int i=arr.size()-1;i>=1;i--){
            if(arr.get(i)>arr.get(i-1)){
                return arr.get(i-1);
            }
        }
        return -1;

    }
         
    }

```

---

[View on LeetCode](https://leetcode.com/problems/second-largest-digit-in-a-string/)