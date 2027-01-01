/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {

        //just brute approach, keep checking 1,2,3...n
        
        // int i=1;
        // while(i<=n){
        //     if(isBadVersion(i)) return i;
        //     i++;
        // }
        // return -1;


        //Optimal-Binary Search

        int low=1, high=n;
        while(low<high){
            int mid=low+(high-low)/2;
            if(isBadVersion(mid)) high=mid;
            else low=mid+1;
        }
        return low;
    }
}