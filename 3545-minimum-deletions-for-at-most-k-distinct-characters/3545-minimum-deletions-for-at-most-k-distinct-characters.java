
class Solution {
    public int minDeletion(String s, int k) {
        Map<Character, Integer> freqMap = new HashMap<>();
        for (char c : s.toCharArray()) {
            freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
        }

        int distinctCount = freqMap.size();
        if (distinctCount <= k) {
            return 0;
        }

        List<Integer> frequencies = new ArrayList<>(freqMap.values());
        Collections.sort(frequencies);

        int deletions = 0;
        int toRemove = distinctCount - k;
        for (int i = 0; i < toRemove; i++) {
            deletions += frequencies.get(i);
        }

        return deletions;
    }
}
