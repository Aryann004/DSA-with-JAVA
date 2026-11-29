class Solution {
    public int longestOnes(int[] nums, int k) {
        int n = nums.length;
        int i = 0, j = 0;
        int zero =0;
        int ans =0;
        for (j =0; j < n; j++) {
            if(nums[j] == 0) {
            zero++;
            }
            while(zero > k) {
                if(nums[i] == 0) {
                    zero--;
                }
                i++;
            }
            ans=Math.max(ans, j - i + 1);
        }
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna