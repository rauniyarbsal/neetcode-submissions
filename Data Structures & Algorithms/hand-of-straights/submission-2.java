class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        int n = hand.length;

        if(n % groupSize != 0) return false;

        if(n < groupSize) return false;

        TreeMap<Integer, Integer> freqMap = new TreeMap<>();

        for(int x: hand){
            freqMap.put(x, freqMap.getOrDefault(x, 0) + 1);

        }

        while(freqMap.size() > 0){
            int start = freqMap.firstKey();

            for(int i=0; i < groupSize; i++){
                int card = start + i;

                if(freqMap.containsKey(card)){
                    freqMap.put(card, freqMap.get(card) - 1);

                    if(freqMap.get(card) <= 0) freqMap.remove(card);

                }else return false;

            }
        }

        return true;
    }
}
