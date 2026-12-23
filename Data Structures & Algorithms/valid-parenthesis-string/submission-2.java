class Solution {
    public boolean checkValidString(String s) {
        int minOpen = 0, maxOpen = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch == '(') {
                minOpen++;
                maxOpen++;

            } else if (ch == ')') {
                minOpen--;
                maxOpen--;

            } else {
                // '*' can be ')', '(' or empty
                minOpen--;
                maxOpen++;
            }

            // All possible interpretations are invalid
            if (maxOpen < 0) return false;

            // Discard invalid negative balances
            minOpen = Math.max(0, minOpen);
        }

        return minOpen == 0;
    }
}