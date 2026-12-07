class Solution {

    //RECURSION
    static void recur(int index, int[] nums, List<List<Integer>> res,  List<Integer>list, int n, int target, int sum){
        
        if(sum==target){
        res.add(new ArrayList<>(list)); //add list's copy and not the list itself; res.add(list);
        return;
        }
        if(sum>target || index==n) return; 

        list.add(nums[index]);
        sum+=nums[index];
        recur(index+1, nums, res, list, n, target, sum); 

        list.remove(list.size()-1);
        sum-=nums[index];
        
        int nextIndex=index+1;
        while(nextIndex<n && nums[nextIndex]== nums[index]) nextIndex++;
        
        recur(nextIndex, nums, res, list, n, target, sum);
    }

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<Integer> list= new ArrayList<>();
        List<List<Integer>> res= new ArrayList<>();
        int n=candidates.length;
        int sum=0;
        Arrays.sort(candidates);
        recur(0, candidates, res, list, n, target, sum);
        return res;
    }
}