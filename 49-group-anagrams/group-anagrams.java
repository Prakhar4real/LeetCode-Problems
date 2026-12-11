class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map=new HashMap<>();
        StringBuilder sb=new StringBuilder(); //VERY IMP to use stringbuilder as constraints is long

        for(String word:strs){
            int[] freq=new int[26];

            for(int i=0; i<word.length(); i++) freq[word.charAt(i)-'a']++; //store freq of each character

            sb.setLength(0); //reset stringbuilder so previous word's key doesn't carry over

            for(int i=0; i<26; i++) sb.append('#').append(freq[i]); //add '#' so multi-digit counts never collide (e.g. #1#1 vs #11)

            String key=sb.toString();
            
            if(!map.containsKey(key)) map.put(key, new ArrayList<>());

            map.get(key).add(word);
        }

        return new ArrayList<>(map.values());
    }
}