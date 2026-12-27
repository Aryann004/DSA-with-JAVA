class Solution {
    public String trafficSignal(int timer) {
        String[] dp = new String[1001];
        dp[0] = "Green";
        dp[1] = "Invalid";
        dp[30] = "Orange";
        dp[31] = "Red";
        dp[91] = "Invalid";
        for (int c = 1; c <= timer; c++) {
            if (dp[c] != null) continue;
            dp[c] = dp[c - 1];
        }
        return dp[timer];
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna