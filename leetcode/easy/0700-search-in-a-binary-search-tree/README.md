# Search in a Binary Search Tree

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given the `root` of a binary search tree (BST) and an integer `val`.

Find the node in the BST that the node's value equals `val` and return the subtree rooted with that node. If such a node does not exist, return `null`.

 

 **Example 1:** 

```
Input: root = [4,2,7,1,3], val = 2
Output: [2,1,3]

```

 **Example 2:** 

```
Input: root = [4,2,7,1,3], val = 5
Output: []

```

 

 **Constraints:** 

- The number of nodes in the tree is in the range `[1, 5000]`.
- `1 <= Node.val <= 107`
- `root` is a binary search tree.
- `1 <= val <= 107`

## Solution

**Language:** Java  
**Runtime:** 0 ms (beats 100.00%)  
**Memory:** 47.2 MB (beats 7.73%)  
**Submitted:** 2027-01-02T13:06:05.955Z  

```java
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public TreeNode searchBST(TreeNode root, int val) {
        //base condition
        if(root==null)return null;
        if(root.val == val) return root;

        if(val > root.val){
            //move to right;
            return searchBST(root.right,val);
        }else if(val<root.val){
            //move to left
            return searchBST(root.left,val);
        }
        // searchBST(root,val);
        return null;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/search-in-a-binary-search-tree/)