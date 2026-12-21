class Solution {
    public int findCheapestPrice(int n, int[][] flights,
                                 int src, int dst, int k) {

        int[] prices = new int[n];

        Arrays.fill(prices, Integer.MAX_VALUE);

        prices[src] = 0;

        // At most k + 1 flights
        for (int i = 0; i <= k; i++) {

            int[] temp = prices.clone();

            for (int[] flight : flights) {

                int from = flight[0];
                int to = flight[1];
                int price = flight[2];

                // Cannot reach the starting airport yet
                if (prices[from] == Integer.MAX_VALUE) {
                    continue;
                }

                temp[to] = Math.min(
                    temp[to], prices[from] + price
                );
            }

            prices = temp;
        }

        return prices[dst] == Integer.MAX_VALUE
                ? -1 : prices[dst];
    }
}

/*
    Remember these four important operations
Operation	Reason
Arrays.fill(prices, Integer.MAX_VALUE)	Initially, airports are unreachable.
prices.clone()	Preserve cheaper routes from previous rounds.
Skip if prices[from] == Integer.MAX_VALUE	Cannot travel from an unreachable airport.
temp[to] = Math.min(temp[to], prices[from] + price)	Find the cheapest route without exceeding the flight limit.
At the end of each round, assign prices = temp.
*/