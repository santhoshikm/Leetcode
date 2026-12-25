class Solution {
    public int findGCD(int[] nums) {
        int min = nums[0];
        int max = nums[0];
        for(int i=1;i<nums.length;i++){
            if(nums[i]<min){
                min = nums[i];
            }
            if(nums[i]>max){
                max = nums[i];
            }
        }
        int a = min;
        int b = max;
        while(b != 0){
            int r = a%b;
            a=b;
            b=r;
        }
        return a;
        
    }
}