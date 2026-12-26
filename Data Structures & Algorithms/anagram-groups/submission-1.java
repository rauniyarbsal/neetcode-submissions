class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> mp = new HashMap<>();

        for(String st: strs){
            String key = helper(st);

            mp.computeIfAbsent(key, k-> new ArrayList<>()).add(st);
        }


        return new ArrayList<>(mp.values());
    }

    public String helper(String word){
        char []ch = word.toCharArray();

        Arrays.sort(ch);

        return new String(ch);
    }
}
