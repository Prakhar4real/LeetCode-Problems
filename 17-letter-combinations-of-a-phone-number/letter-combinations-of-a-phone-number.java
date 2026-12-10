class Solution {
    static void func(int index, String digits, HashMap<Character,char[]> map, List<String> list, String temp){
        if(index>=digits.length()){
            list.add(temp);
            return;
        }
        if(digits.length()==0) return;

        char[] arr=map.get(digits.charAt(index)); //getting the values of each digits
        for(char c:arr){ //critical to traverse over the value array, so that each chaaracter can be combined.
            func(index+1, digits,map,list,temp+c);
        }
    }
    public List<String> letterCombinations(String digits) {
        String temp="";
        List<String> list=new ArrayList<>();
        HashMap<Character,char[]> map= new HashMap<>();
        map.put('2', new char[]{'a','b','c'});
        map.put('3', new char[]{'d','e','f'});
        map.put('4', new char[]{'g','h','i'});
        map.put('5', new char[]{'j','k','l'});
        map.put('6', new char[]{'m','n','o'});
        map.put('7', new char[]{'p','q','r', 's'});
        map.put('8', new char[]{'t','u','v'});
        map.put('9', new char[]{'w','x','y','z'});

        func(0,digits,map,list, temp);
        return list;
    }
}