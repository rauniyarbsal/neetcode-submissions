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
/*
One final understanding check
Suppose we change the order of operations:
a = a ^ b;
int carry = (a & b) << 1;
b = carry;


Would this still produce the correct answer? Why or why not?

Why does the order matter?
XOR converts overlapping 1 bits into 0. However, those overlapping bits are exactly what AND needs to identify the carry.

If we perform XOR first, we destroy that information before calculating the carry.

Interview explanation:
Both XOR and AND depend on the original values of a and b. Therefore, I calculate and preserve the carry before modifying a with XOR. Otherwise, I could lose the original carry information and produce an incorrect result.

Mental shortcut: Preserve carry → Calculate partial sum → Assign carry → Repeat until carry is zero.
*/