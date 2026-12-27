class Solution {
    public double myPow(double x, int n) {
        double res = 1;
        long exp = n;

        if(exp < 0){
            x = 1.0 / x;
            exp = -exp;

        }

        while(exp > 0){

            if(exp % 2 != 0){

                res *= x;
            }

            x *= x;

            exp /= 2;
        }

        return res;
    }
}
