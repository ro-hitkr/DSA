class Solution {
    public int minDeletion(String s, int k) {
        if (s == null || s.isEmpty() || k <= 0) {
            return s == null ? 0 : s.length();
        }

        Map<Character, Integer> hm = new HashMap<>();
        for (char ch : s.toCharArray()) {
            hm.put(ch, hm.getOrDefault(ch, 0) + 1);
        }

        int distinct = hm.size();
        if (distinct <= k) {
            return 0;
        }

        List<Integer> counts = new ArrayList<>(hm.values());
        Collections.sort(counts); // ascending: smallest frequencies first

        int deletions = 0;
        int toRemove = distinct - k;
        for (int i = 0; i < toRemove; i++) {
            deletions += counts.get(i);
        }

        return deletions;
    }
    }
