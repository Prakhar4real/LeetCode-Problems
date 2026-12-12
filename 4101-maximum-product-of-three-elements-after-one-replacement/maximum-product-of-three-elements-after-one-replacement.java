class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        int n=nums.length;

        long min1=nums[0], min2=nums[1];
        long max1=nums[n-1], max2=nums[n-2];

        long pair1=Math.abs(min1*min2);
        long pair2=Math.abs(max1*max2);
        long pair3=Math.abs(min1*max1);

        long best=Math.max(pair1, Math.max(pair2,pair3));

        return best*100000L;
    }
}