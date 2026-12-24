class Solution {
    public int ladderLength(String beginWord, String endWord,
                            List<String> wordList) {

        Set<String> words = new HashSet<>(wordList);

        if (!words.contains(endWord)) return 0;

        Queue<String> q = new LinkedList<>();

        q.offer(beginWord);
        words.remove(beginWord);

        int level = 1;

        while (!q.isEmpty()) {
            int size = q.size();

            for (int i = 0; i < size; i++) {
                String curr = q.poll();

                if (curr.equals(endWord)) return level;

                char[] chars = curr.toCharArray();

                for (int j = 0; j < chars.length; j++) {
                    char original = chars[j];

                    for (char ch = 'a'; ch <= 'z'; ch++) {
                        if (ch == original) continue;

                        chars[j] = ch;

                        String newWord = new String(chars);

                        if (words.contains(newWord)) {
                            q.offer(newWord);
                            words.remove(newWord);
                        }
                    }

                    // Restore original character
                    chars[j] = original;
                }
            }

            level++;
        }

        return 0;
    }
}