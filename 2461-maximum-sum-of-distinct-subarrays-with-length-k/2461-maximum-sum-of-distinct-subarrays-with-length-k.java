import java.util.*;

class Solution {
    public long maximumSubarraySum(int[] nums, int k) {

        long c = 0;
        long max = 0;

        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < nums.length; i++) {

            c += nums[i];
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);

            if(i >= k) {
                c -= nums[i-k];

                map.put(nums[i-k], map.get(nums[i-k]) - 1);

                if(map.get(nums[i-k]) == 0) {
                    map.remove(nums[i-k]);
                }
            }

            if(i >= k-1 && map.size() == k) {
                max = Math.max(max, c);
            }
        }

        return max;
    }
}