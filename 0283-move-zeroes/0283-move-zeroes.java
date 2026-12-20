class Solution {
    public void moveZeroes(int[] nums) {
        int slow = 0;
        int fast = 0;

        while (fast < nums.length){
            if (nums[fast] != 0 && nums[slow] == 0){
                nums[slow] = nums[fast];
                nums[fast] = 0;
                slow++;
            }
            if (nums[fast] == 0 && nums[slow] != 0) slow = fast;
            
            fast++;
        }
    }
}