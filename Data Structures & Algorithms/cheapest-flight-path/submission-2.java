class Solution {
    public int findCheapestPrice(int n, int[][] flights,
                                 int src, int dst, int k) {

        // 1. Construct weighted adjacency list
        List<List<int[]>> adjList = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adjList.add(new ArrayList<>());
        }

        for (int[] flight : flights) {
            adjList.get(flight[0]).add(
                new int[]{flight[1], flight[2]}
            );
        }

        // 2. Initialize DP
        int[][] dp = new int[n][k + 2];

        for (int[] row : dp) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        dp[src][0] = 0;

        // 3. Initialize BFS
        Queue<int[]> q = new LinkedList<>();

        // [airport, cost, flightsTaken]
        q.offer(new int[]{src, 0, 0});

        int minCost = Integer.MAX_VALUE;

        while (!q.isEmpty()) {
            int[] curr = q.poll();

            int airport = curr[0];
            int cost = curr[1];
            int flightsTaken = curr[2];

            // Skip stale entries
            if (cost > dp[airport][flightsTaken]) continue;

            // Destination reached
            if (airport == dst) {
                minCost = Math.min(minCost, cost);
                continue;
            }

            // Flight limit reached
            if (flightsTaken == k + 1) continue;

            // Explore neighbors
            for (int[] neighbor : adjList.get(airport)) {
                int nextAirport = neighbor[0];
                int price = neighbor[1];

                int newCost = cost + price;
                int newFlights = flightsTaken + 1;

                // Only explore improved routes
                if (newCost < dp[nextAirport][newFlights]) {
                    dp[nextAirport][newFlights] = newCost;

                    q.offer(new int[]{
                        nextAirport, newCost, newFlights
                    });
                }
            }
        }

        return minCost == Integer.MAX_VALUE ? -1 : minCost;
    }
}