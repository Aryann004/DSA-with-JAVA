class Solution {
    public long appealSum(String s) {
        long sum=0;
        int[] pref=new int[26];
        int n=s.length();
        Arrays.fill(pref,-1);
        for(int i=0;i<n;i++) {
            long lc = i-pref[s.charAt(i)-'a'];;
            long rc = n-i;
            sum+=((lc)*(rc));
pref[s.charAt(i)-'a']=i;
        }
        return sum;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna