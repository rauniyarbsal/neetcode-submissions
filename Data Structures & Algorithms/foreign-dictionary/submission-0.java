class Solution {
    public String foreignDictionary(String[] words) {
       Map<Character, Set<Character>> adjList = new HashMap<>();
       Map<Character, Integer> indegree = new HashMap<>();

       for(String word: words){
            for(char ch: word.toCharArray()){
                adjList.putIfAbsent(ch, new HashSet<>());
                indegree.put(ch, 0);

            }
       }

       for(int i=0; i < words.length-1; i++){
            String w1 = words[i];
            String w2 = words[i + 1];

            int minLen = Math.min(w1.length(), w2.length());

            //invalid prefix
            if(w1.length() > w2.length() && w1.startsWith(w2)){
                return "";

            }

            for(int j=0; j < minLen; j++){
                char u = w1.charAt(j);
                char v = w2.charAt(j);

                if(u != v){
                    if(adjList.get(u).add(v)){
                        indegree.put(v, indegree.get(v) + 1);

                    }

                    break;
                }
            }
       }

       Queue<Character> q = new LinkedList<>();

       for(char ch: indegree.keySet()){
            if(indegree.get(ch) == 0){
                q.offer(ch);

            }
       }

       StringBuilder ans = new StringBuilder();

       while(!q.isEmpty()){
            char ch = q.poll();

            ans.append(ch);

            for(char neighbor: adjList.get(ch)){
                indegree.put(neighbor, indegree.get(neighbor)-1);

                if(indegree.get(neighbor) == 0){
                    q.offer(neighbor);

                }
            }
       }

       return (ans.length() == indegree.size()) ? ans.toString() : "";
    }
}
