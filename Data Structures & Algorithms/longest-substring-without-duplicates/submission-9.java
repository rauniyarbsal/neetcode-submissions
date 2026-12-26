class Solution {
    public int lengthOfLongestSubstring(String s) {
        
        // int maxLen = -1;

        // for(int i=0; i < s.length(); i++){
        //     int []freq = new int[256];
        //     Arrays.fill(freq, -1);

        //     for(int j=0; j < s.length(); j++){
        //         char ch = s.charAt(j);

        //         if(freq[ch] > -1){
        //             break;

        //         }

        //         if((j - i + 1) > maxLen){
        //             maxLen = j - i + 1;

        //         }

        //         freq[ch] = j;
        //     }
        // }

        // return maxLen;

        int maxLen = -1;
        int []hash = new int[256];
        Arrays.fill(hash, -1);

        if(s.length() == 0) return 0;

        int l = 0, r = 0;

        while(r < s.length()){
            if(hash[s.charAt(r)] > -1){
                l = Math.max(l, hash[s.charAt(r)] + 1);

            }

            if((r - l + 1) > maxLen){
                maxLen = r - l + 1;

            }

            hash[s.charAt(r)] = r;

            r++;
        }

        return maxLen;
    }
}
