class Solution {
    private long LCM(long a, long b){
        if(a < b){
            long temp = b;
            b = a;
            a = temp;
        }
        long prod = a * b;
        while(b != 0){
            long temp = b;
            b = a % b;
            a = temp;
        }
        return prod/a;
    }
    public int nthUglyNumber(int n, int a, int b, int c) {
        long l = 1, r = 2000000000;
        long ab = LCM(a, b);
        long bc = LCM(b, c);
        long ac = LCM(a, c);
        long abc = LCM(a, LCM(b, c));
        while(l <= r){
            long mid = l + (r - l)/2;
            long fa = mid/a;
            long fb = mid/b;
            long fc = mid/c;
            long fab = mid/ab;
            long fbc = mid/bc;
            long fac = mid/ac;
            long fabc = mid/abc;
            long pos = (fa + fb + fc) - (fab + fbc + fac) + fabc;
            if( pos >= n ){
                r = mid-1;
            }else{
                l = mid+1;
            }
        }
        return (int)l;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna