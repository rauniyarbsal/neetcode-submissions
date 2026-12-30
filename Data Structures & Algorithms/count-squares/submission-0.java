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