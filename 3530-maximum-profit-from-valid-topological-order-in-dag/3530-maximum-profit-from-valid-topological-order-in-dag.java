class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        // Step 1: for every node, a bitmask of the nodes that must come before it
        int[] need = new int[n];
        for (int[] e : edges) need[e[1]] |= 1 << e[0];
        // Step 2: best[mask] = top profit when exactly the set "mask" fills the first positions
        int[] best = new int[1 << n];
        Arrays.fill(best, -1);
        best[0] = 0;
        for (int mask = 0; mask < (1 << n); mask++) {
            if (best[mask] < 0) continue;
            // Step 3: the next node takes this position
            int pos = Integer.bitCount(mask) + 1;
            for (int v = 0; v < n; v++) {
                // Step 4: v must be unused and have all its parents already placed
                if ((mask >> v & 1) == 0 && (need[v] & mask) == need[v]) {
                    int nxt = mask | 1 << v;
                    best[nxt] = Math.max(best[nxt], best[mask] + score[v] * pos);
                }
            }
        }
        // Step 5: every node placed
        return best[(1 << n) - 1];
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna