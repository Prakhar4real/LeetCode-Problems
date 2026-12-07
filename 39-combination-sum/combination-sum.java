// class Solution {

//     //RECURSION
//     static void recur(int index, int[] nums, List<List<Integer>> res,  List<Integer>list, int n, int target, int sum){
//         if(index==n){
//             if(sum==target){
//                 res.add(new ArrayList<>(list));
//                 return;
//             }
//             if(sum>target || index==n) return;
//         }
//         list.add(nums[index]);
//         sum+=nums[index];
//         recur(index, nums, res, list, n, target, sum);
//         list.remove(list.size()-1);
//         sum-=nums[index];
//         recur(index+1, nums, res, list, n, target, sum);
//     }
//     public List<List<Integer>> combinationSum(int[] candidates, int target) {
//         List<Integer> list= new ArrayList<>();
//         List<List<Integer>> res= new ArrayList<>();
//         int n=candidates.length;
//         int sum=0;
//         recur(0, candidates, res, list, n, target, sum);
//         return res;
//     }
// }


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
        recur(index, nums, res, list, n, target, sum); //stay at 'index' and not 'index+1' because the same number can be picked again

        list.remove(list.size()-1);
        sum-=nums[index];
        recur(index+1, nums, res, list, n, target, sum); //not picking nums[index]. move to 'index+1' to try the next element
    }

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<Integer> list= new ArrayList<>();
        List<List<Integer>> res= new ArrayList<>();
        int n=candidates.length;
        int sum=0;
        recur(0, candidates, res, list, n, target, sum);
        return res;
    }
}