class Solution {
    public int longestSubarray(int[] nums) {
        int n=nums.length;
        if(n<=2) return n;

        int[] end=new int[n];
        int[] start=new int[n];

        end[0]=1;//count how many numbers are in order from left to right
        for(int i=1; i<n; i++) end[i]=(nums[i]>=nums[i-1])? end[i-1]+1 : 1;
        

        start[n-1]=1;//count how many numbers are in order from right to left
        for(int i=n-2; i>=0; i--) start[i]=(nums[i]<=nums[i+1])? start[i+1]+1 : 1;
        

        int ans=1;
        for(int i=0; i<n; i++){
            //do not change anything
            ans=Math.max(ans, end[i]);

            if(i>0) ans=Math.max(ans, end[i-1]+1);//change nums[i] to match the left side; add 1 to left length

            if(i+1<n) ans=Math.max(ans, start[i+1]+1);//change nums[i] to match the right side; add 1 to right length

            if(i>0 && i+1<n && nums[i-1]<=nums[i+1]) ans=Math.max(ans, end[i-1]+1+start[i+1]);//join left side+nums[i]+right side if left end<=right start
            
        }

        return ans;
    }
}