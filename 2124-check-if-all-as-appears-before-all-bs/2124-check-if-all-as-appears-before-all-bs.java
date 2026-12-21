class Solution {
    public boolean checkString(String s) {
        int n = s.length();
        int la = -1, fb = n;
        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            if (c == 'a')
                la = i;
            else if (c == 'b' && fb == n)
                fb = i;
        }
        return la < fb;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna