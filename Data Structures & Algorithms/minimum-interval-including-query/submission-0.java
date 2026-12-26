class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {
        Arrays.sort(intervals, (a,b)-> Integer.compare(a[0], b[0]));

        int []sortedQueries = queries.clone();
        Arrays.sort(sortedQueries);

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a,b) -> Integer.compare(a[0], b[0])

        );

        Map<Integer, Integer> map = new HashMap<>();

        int i=0;

        for(int query: sortedQueries){

            while(i < intervals.length && intervals[i][0] <= query){
                int left = intervals[i][0];
                int right = intervals[i][1];
                int length = right - left + 1;

                pq.offer(new int[]{length, right});

                i++;
            }

            while(!pq.isEmpty() && pq.peek()[1] < query){
                pq.poll();

            }

            map.put(query, pq.isEmpty() ? -1 : pq.peek()[0]);
        }

        int []ans = new int[queries.length];

        for(int j=0; j < queries.length; j++){

            ans[j] = map.get(queries[j]);
        }

        return ans;
    }
}
