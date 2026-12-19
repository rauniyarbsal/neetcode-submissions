class Solution {
    public List<Integer> partitionLabels(String s) {
        int start = 0, end = 0;
        int []lastSeen = new int[26];

        for(int i=0; i < s.length(); i++){ //tracking last occurence of each char in string s
            lastSeen[s.charAt(i) - 'a'] = i;

        }

        List<Integer> ans = new ArrayList<>();

        for(int i=0; i < s.length(); i++){
            int getLastOccurence = lastSeen[s.charAt(i) - 'a'];

            end = Math.max(end, getLastOccurence);

            if(i == end){ 
                ans.add(end - start + 1);
                start = i + 1;

            }

        }

        return ans;
    }
}
