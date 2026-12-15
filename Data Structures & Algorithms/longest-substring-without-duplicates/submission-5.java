class Solution {
    public int lengthOfLongestSubstring(String s) {
        int l = 0, r =0, maxLen = 0;
        int []freq = new int[256];

        Arrays.fill(freq, -1);

        while(r < s.length()){
            if(freq[s.charAt(r)] >= 0){
                l = Math.max(l, freq[s.charAt(r)] + 1);

            }

            maxLen = Math.max(maxLen, r - l + 1);

            freq[s.charAt(r)] = r;

            r++;
        }

        return maxLen;
    }
}
