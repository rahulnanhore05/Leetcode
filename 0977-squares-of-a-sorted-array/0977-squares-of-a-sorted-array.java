class Solution {
    public int[] sortedSquares(int[] nums) {
        int[] sol = new int[nums.length];
        int left = 0;
        int right = nums.length-1;
        int tracker = sol.length-1;

        while (left <= right){
            int leftSquare = nums[left]*nums[left];
            int rightSquare = nums[right]*nums[right];
            
            if (leftSquare <= rightSquare){
                sol[tracker] = rightSquare;
                right--;
            }
            if (leftSquare > rightSquare){
                sol[tracker] = leftSquare;
                left++;
            }
            tracker--;
        }
        return sol;
    }
}