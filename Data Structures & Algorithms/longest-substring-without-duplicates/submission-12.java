class Solution {
    public int lengthOfLongestSubstring(String s) {
        
        int maxLen = -1;

        if(s.length() == 0) return 0;

        for(int i=0; i < s.length(); i++){
            int []freq = new int[256];

            for(int j=i; j < s.length(); j++){
                char ch = s.charAt(j);

                if(freq[ch] == 1){
                    break;

                }

                if((j - i + 1) > maxLen){
                    maxLen = j - i + 1;

                }

                freq[ch] = 1;
            }
        }

        return maxLen;

    }
}
