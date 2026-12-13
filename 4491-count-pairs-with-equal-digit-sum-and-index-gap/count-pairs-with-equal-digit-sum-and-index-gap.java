class Solution {
    static int digit(int num){
        int sum=0;
        while(num>0){
            sum+=num%10;
            num=num/10;
        }
        return sum;
    }
    public long countPairs(int[] nums, int d) {
        int[] sums=new int[nums.length];
        for(int i=0; i<nums.length; i++) sums[i]=digit(nums[i]);

        long[]count=new long[82];//MAX DIGIt sum for nums[i]<=10.pow(9) is 81
        long pairs=0;
        for(int i=d; i<nums.length; i++){
            count[sums[i-d]]++;
            pairs+=count[sums[i]];
        }
        return pairs;
    }
}