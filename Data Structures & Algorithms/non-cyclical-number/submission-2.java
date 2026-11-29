class Solution {
    public boolean isHappy(int n) {
        Set<Integer> seen = new HashSet<>();

        int sum = 0;

        while(n > 1){
            sum = findSum(n);
            n = sum;

            if(!seen.add(n)) return false;

        }

        return true;
        
    }

    public int findSum(int n){
        int sum = 0;

        while(n != 0){
            int digit = n % 10;
            sum += digit * digit;
            n /= 10;

        }

        return sum;
    }
}
