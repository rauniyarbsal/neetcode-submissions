class Solution {
    public int leastInterval(char[] tasks, int n) {
        int []freq = new int[26];

        for(char ch: tasks){
            freq[ch - 'A']++;

        }

        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

        for(int i=0; i < 26; i++){
            if(freq[i] > 0) pq.offer(freq[i]);

        }

        int time = 0;

        Queue<int[]> cooldown = new LinkedList<>();  // [remainingFrequency, availableTime]

        while(!pq.isEmpty() || !cooldown.isEmpty()){
            time++;

            if(!cooldown.isEmpty() && time >= cooldown.peek()[1]){
                
                pq.offer(cooldown.poll()[0]);
            }

            if(!pq.isEmpty()){
                int getTask = pq.poll();

                int remTask = getTask - 1;

                if(remTask > 0) cooldown.offer(new int[]{remTask, time + n + 1});
            }
        }

        return time;
    }
}
