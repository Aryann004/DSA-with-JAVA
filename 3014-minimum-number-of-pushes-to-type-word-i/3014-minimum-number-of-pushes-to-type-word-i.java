class Solution {
    public int minimumPushes(String word) {
        int n = word.length();
        HashMap<Character, Integer> map = new HashMap<>();
        // "xycdefghij"
        for (int i = 0; i < n; i++) {
            char ch = word.charAt(i);
            if (!map.containsKey(ch) && map.size() < 8) {
                map.put(ch, 1);
            } else if (!map.containsKey(ch) && (map.size() >= 8 && map.size() < 16)) {
                map.put(ch, 2);
            } else if (!map.containsKey(ch) && (map.size() >= 16 && map.size() < 24)) {
                map.put(ch, 3);
            } else if (!map.containsKey(ch) && (map.size() >= 24 && map.size() < 32)) {
                map.put(ch, 4);
            }
        }
        
        int ans = 0;
        for (int i = 0; i < n; i++) {
            char ch = word.charAt(i);
            int val = map.get(ch);
            ans += val;
        }

        return ans;

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna