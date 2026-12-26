class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {

        // Sort intervals by starting point
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        // Preserve original query order
        int[] sortedQueries = queries.clone();
        Arrays.sort(sortedQueries);

        // [intervalLength, rightEndpoint]
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );

        Map<Integer, Integer> map = new HashMap<>();

        int i = 0;

        for (int query : sortedQueries) {

            // Insert eligible intervals
            while (i < intervals.length &&
                   intervals[i][0] <= query) {

                int left = intervals[i][0];
                int right = intervals[i][1];

                pq.offer(new int[]{right - left + 1, right});

                i++;
            }

            // Remove expired intervals
            while (!pq.isEmpty() && pq.peek()[1] < query) {
                pq.poll();
            }

            // Store minimum valid interval length
            map.put(query, pq.isEmpty() ? -1 : pq.peek()[0]);
        }

        // Reconstruct original query order
        int[] ans = new int[queries.length];

        for (int j = 0; j < queries.length; j++) {
            ans[j] = map.get(queries[j]);
        }

        return ans;
    }
}