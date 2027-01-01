# First Bad Version

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are a product manager and currently leading a team to develop a new product. Unfortunately, the latest version of your product fails the quality check. Since each version is developed based on the previous version, all the versions after a bad version are also bad.

Suppose you have `n` versions `[1, 2,..., n]` and you want to find out the first bad one, which causes all the following ones to be bad.

You are given an API `bool isBadVersion(version)` which returns whether `version` is bad. Implement a function to find the first bad version. You should minimize the number of calls to the API.

 

Original
Java
 **Example 1:** 

```
Input: n = 5, bad = 4
Output: 4
Explanation:
call isBadVersion(3) -> false
call isBadVersion(5) -> true
call isBadVersion(4) -> true
Then 4 is the first bad version.

```

 **Example 2:** 

```
Input: n = 1, bad = 1
Output: 1

```

 

 **Constraints:** 

- `1 <= bad <= n <= 231 - 1`

## Solution

**Language:** Java  
**Runtime:** 22 ms (beats 5.48%)  
**Memory:** 42.1 MB (beats 6.78%)  
**Submitted:** 2027-01-01T12:04:14.511Z  

```java
/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
       //find first false using binary search the immidiate next to false is ans;
       //but how to determine ehat is false and what is true; 
       int start = 1;
       while(start<n){
            int mid = start + (n-start)/2;

            if(isBadVersion(mid)==true){
               n=mid;
            }else if(isBadVersion(mid)==false){
                start = mid+1;
            }
       }
       return start;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/first-bad-version/)