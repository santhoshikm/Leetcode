class Solution {
    public int countPrimes(int n) {
        int count = 0;

        for (int i = 2; i < n; i++) {
            boolean f = true;

            if (i % 2 == 0) {
                if (i != 2) {
                    f = false;
                }
            } else {
                for (int j = 3; j * j <= i; j += 2) {
                    if (i % j == 0) {
                        f = false;
                        break;
                    }
                }
            }

            if (f) {
                count++;
            }
        }

        return count;
    }
}