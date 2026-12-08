// class Solution {
//     public int minimumAverageDifference(int[] nums) {
//         int n=nums.length;
//         int bestIndex=0, minAvg=Integer.MAX_VALUE;

//         for(int i=0; i<n; i++){
//             long leftAvg=left(nums,n,i);
//             long rightAvg=right(nums,n,i);
//             long indexAvg= Math.abs(leftAvg-rightAvg);
//             if(indexAvg<minAvg){
//                 minAvg=indexAvg;
//                 bestIndex=i;
//             }
//         }
//         return bestIndex;
//     }
// }

class Solution {
    static long left(long leftSum, int i){
        return leftSum/(i+1);
    }
    static long right(long totalSum, long leftSum, int n, int i){
        int rightCount=n-i-1;
        if(rightCount==0) return 0;
        return(totalSum-leftSum)/rightCount;
    }

    public int minimumAverageDifference(int[] nums){
        int n=nums.length;
        long totalSum=0;

        for(int num:nums) totalSum+=num;
        
        long leftSum=0;
        int bestIndex=0;
        long minAvg=Long.MAX_VALUE;

        for(int i=0;i<n; i++){
            leftSum+=nums[i];
            long leftAvg= left(leftSum,i);
            long rightAvg= right(totalSum,leftSum,n,i);
            long indexAvg= Math.abs(leftAvg-rightAvg);

            if(indexAvg<minAvg){
                minAvg=indexAvg;
                bestIndex=i;
            }
        }
        return bestIndex;
    }
}