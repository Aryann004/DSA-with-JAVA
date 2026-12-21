class Solution {
    private String a, b;
    private int n, m;
    private boolean[][][] seen;
    public boolean possiblyEquals(String s1, String s2) {
        a = s1;
        b = s2;
        n = a.length();
        m = b.length();
        seen = new boolean[n + 1][m + 1][2000];
        return dfs(0, 0, 0);
    }
    private boolean dfs(int i, int j, int diff) {
        if (i == n && j == m) return diff == 0;
        if (seen[i][j][diff + 1000]) return false;
        seen[i][j][diff + 1000] = true;
        if (diff == 0) {
            if (i < n && Character.isDigit(a.charAt(i))) {
                int num = 0;
                for (int k = i; k < n && k < i + 3
                        && Character.isDigit(a.charAt(k)); k++) {
                    num = num * 10 + (a.charAt(k) - '0');
                    if (dfs(k + 1, j, num)) return true;
                }
                return false;
            }
            if (j < m && Character.isDigit(b.charAt(j))) {
                int num = 0;
                for (int k = j; k < m && k < j + 3
                        && Character.isDigit(b.charAt(k)); k++) {
                    num = num * 10 + (b.charAt(k) - '0');
                    if (dfs(i, k + 1, -num)) return true;
                }
                return false;
            }
            return i < n && j < m
                    && a.charAt(i) == b.charAt(j)
                    && dfs(i + 1, j + 1, 0);
        }
        if (diff > 0) {
            if (j >= m) return false;
            char c = b.charAt(j);
            if (Character.isDigit(c)) {
                int num = 0;
                for (int k = j; k < m && k < j + 3
                        && Character.isDigit(b.charAt(k)); k++) {
                    num = num * 10 + (b.charAt(k) - '0');
                    if (dfs(i, k + 1, diff - num)) return true;
                }
                return false;
            }
            return dfs(i, j + 1, diff - 1);
        }
        if (i >= n) return false;
        char c = a.charAt(i);
        if (Character.isDigit(c)) {
            int num = 0;
            for (int k = i; k < n && k < i + 3
                    && Character.isDigit(a.charAt(k)); k++) {
                num = num * 10 + (a.charAt(k) - '0');
                if (dfs(k + 1, j, diff + num)) return true;
            }
            return false;
        }
        return dfs(i + 1, j, diff + 1);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna