class SuperPow {
    private static final int MOD = 1337;

    public int superPow(int a, int[] b) {
        int base = a % MOD;
        int result = 1;

        for (int digit : b) {
            result = (powMod(result, 10) * powMod(base, digit)) % MOD;
        }

        return result;
    }

    private int powMod(int x, int exp) {
        int res = 1;
        long cur = x % MOD;

        while (exp > 0) {
            if ((exp & 1) == 1) {
                res = (int) ((res * cur) % MOD);
            }
            cur = (cur * cur) % MOD;
            exp >>= 1;
        }

        return res;
    }
}