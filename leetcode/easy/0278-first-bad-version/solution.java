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