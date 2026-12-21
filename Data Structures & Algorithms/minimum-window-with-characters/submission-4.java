class Solution {
    public String minWindow(String s, String t) {
        if(s.length() < t.length()) return "";

        int []freq = new int[256];

        for(char ch: t.toCharArray()) freq[ch]++; // insert t's char into freq

        int l = 0, r = 0, count = 0;
        int startIdx = -1, minLen = Integer.MAX_VALUE;

        while(r < s.length()){
            freq[s.charAt(r)]--; 

            if(freq[s.charAt(r)] >= 0) count++;

            while(count == t.length()){

                if(minLen > (r - l + 1)){
                    startIdx = l;
                    minLen = r - l + 1;

                }

                freq[s.charAt(l)]++;
                if(freq[s.charAt(l)] > 0) count--;

                l++;
            }

            r++;

        }

        return (startIdx == -1) ? "" : s.substring(startIdx, startIdx + minLen);
        
    }
}


