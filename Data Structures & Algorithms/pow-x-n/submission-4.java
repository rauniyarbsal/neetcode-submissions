class Solution {
    public double myPow(double x, int n) {
        double res = 1.0;
        long exp = n;

        // Handle negative exponent
        if (exp < 0) {
            x = 1.0 / x;
            exp = -exp;
        }

        while (exp > 0) {

            // Capture extra factor for odd exponent
            if (exp % 2 != 0) {
                res *= x;
            }

            // Square the base
            x *= x;

            // Halve the exponent
            exp /= 2;
        }

        return res;
    }
}