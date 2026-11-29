class Solution {
    static int rev(int num){
        int rev=0;
        while(num>0){
            int digit=num%10;
            rev= rev*10+digit;
            num=num/10;
        }
        return rev;
    }
    public int findMirrorException(int[] nums) {
        Set<Integer> set= new HashSet<>();
        for(int num:nums) set.add(num);
        int num=0;
        for(int n:set){
            num=rev(n);
            if(!set.contains(num)) return n;
        }
        return -1;
    }
}