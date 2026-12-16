class Solution {
    public int missingNumber(int[] nums) {
        Set <Integer> set = new HashSet<>(nums.length);
        for(int num: nums){
            set.add(num);
        }
        for(int i=1; i<=nums.length; i++){
            if (!set.contains(i)) return i;
        }
        return 0;
    }
}