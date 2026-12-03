class Solution {
    long lcm(long a, long b){
        return a / gcd(a,b) * b;
    }

    long gcd(long a, long b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    public int nthUglyNumber(int n, int a, int b, int c) {
        long ab = lcm(a, b), bc = lcm(b, c);
        long ac = lcm(a, c), abc = lcm(ab, c);

        long low = 1, high = 2000000000L;

        while(low < high){
            long mid = low + (high - low)/2;
            long freq = mid/a + mid/b + mid/c - mid/ab - mid/bc - mid/ac + mid/abc;

            if(freq < n) low = mid + 1;
            else high = mid;
        }
        return (int)low;
    }
}