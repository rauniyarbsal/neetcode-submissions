class Solution {
    public int reverseBits(int n) {
        
        int result = 0;

        for(int i=0; i < 32; i++){
            
            // 1. extract the LSB bit from right side
            int bit = n & 1;

            //2. make room to put bit in result
            result = result << 1;

            //3. insert extracted bit into result
            result = result | bit;

            //4. remove old bit from n
            n = n >>> 1;
        }

        return result;
    }
}
