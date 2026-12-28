class Solution {
    public int totalMoney(int n) {
        int sum = 0;
        int monday = 1;
        int current = 1;

        for (int i = 1; i <= n; i++) {
            sum += current;
            if (i % 7 == 0) {
                monday++;
                current = monday;
            } else {
                current++;
            }
        }
        return sum;
    }
}