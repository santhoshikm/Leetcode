class Solution {
    public int countBalls(int lowLimit, int highLimit) {
        int[] boxes = new int[46];
        int maxBalls = 0;

        for (int i = lowLimit; i <= highLimit; i++) {
            int curr = i;
            int sum = 0;

            while (curr > 0) {
                sum += curr % 10;
                curr /= 10;
            }

            boxes[sum]++;
            if (boxes[sum] > maxBalls) {
                maxBalls = boxes[sum];
            }
        }

        return maxBalls;
    }
}