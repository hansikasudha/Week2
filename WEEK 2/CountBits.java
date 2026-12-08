class CountBits {
    public int[] countBits(int n) {
        int[] ans = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            // i >> 1 drops the last bit (same as i / 2)
            // i & 1 is 1 if i is odd, 0 if i is even
            ans[i] = ans[i >> 1] + (i & 1);
        }
        return ans;
    }
}