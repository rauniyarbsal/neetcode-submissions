class CountSquares {

    Map<List<Integer>, Integer> freq;

    public CountSquares() {
        freq = new HashMap<>();
    }

    public void add(int[] point) {
        List<Integer> key = Arrays.asList(point[0], point[1]);

        freq.put(key, freq.getOrDefault(key, 0) + 1);
    }

    public int count(int[] point) {
        int x1 = point[0];
        int y1 = point[1];

        int ans = 0;

        for (List<Integer> diagonal : freq.keySet()) {
            int x2 = diagonal.get(0);
            int y2 = diagonal.get(1);

            // Reject invalid diagonals
            if (Math.abs(x1 - x2) != Math.abs(y1 - y2) ||
                x1 == x2) {
                continue;
            }

            // Retrieve frequencies of all three corners
            int diagonalFreq = freq.get(diagonal);

            int corner1Freq = freq.getOrDefault(
                Arrays.asList(x1, y2), 0
            );

            int corner2Freq = freq.getOrDefault(
                Arrays.asList(x2, y1), 0
            );

            // Count all possible combinations
            ans += diagonalFreq * corner1Freq * corner2Freq;
        }

        return ans;
    }
}

/*
Since we're given a query point and need to find three additional points to form a square, a brute-force approach would be to explore every combination of three stored points, which would be expensive.

However, I noticed that if I know the query point and its diagonally opposite point, I can directly determine the remaining two corners because the square's sides must be parallel to the axes.

So, I'll maintain a HashMap that stores each unique point along with its frequency, since duplicate points are allowed.

For each query, I'll iterate through the stored unique points as potential diagonals. To validate a diagonal, I'll check whether the absolute horizontal and vertical distances are equal and nonzero.

Once I find a valid diagonal, I'll derive the remaining two corners by combining the coordinates of the query and diagonal points.

Since duplicate points are treated as separate choices, I'll multiply the frequencies of all three required corners and add that contribution to my final answer.

This gives me an average O(1) time complexity for adding a point, O(N) for counting squares, and O(N) space, where N is the number of unique stored points.
*/