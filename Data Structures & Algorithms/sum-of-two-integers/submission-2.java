class Solution {
    public int getSum(int a, int b) {

        while (b != 0) { // initially b represents second larger input
            int carry = (a & b) << 1; // AND, helps to find carry and we left shift by one place as carry belongs to one place a head of digit on it's left. 

            a = a ^ b;  // XOR, addition without carry

            b = carry; // assigning shifted carry
        }

        return a;
    }
}