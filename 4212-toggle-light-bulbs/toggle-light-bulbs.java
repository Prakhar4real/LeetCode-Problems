class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashSet<Integer> set =new HashSet<>();

        for(int i=0; i<bulbs.size(); i++){
            int num=bulbs.get(i);
            if(set.contains(num)) set.remove(num);
            else set.add(num);
        }

        List<Integer>ans=new ArrayList<>(set);
        Collections.sort(ans);

        return ans;
    }
}