class CountDigitOne {
    public int countDigitOne(int n) {
        long count = 0;
        long num = n;

        for (long i = 1; i <= num; i *= 10) {
            long higher = num / (i * 10);
            long cur = (num / i) % 10;
            long lower = num % i;

            if (cur == 0) {
                count += higher * i;
            } else if (cur == 1) {
                count += higher * i + lower + 1;
            } else {
                count += (higher + 1) * i;
            }
        }

        return (int) count;
    }
}