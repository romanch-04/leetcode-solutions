public class Solution {
    public void moveZeroes(int[] nums) {
        
        int lastNonZero = 0;
        
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                // Swap elements at lastNonZero and i
                int temp = nums[lastNonZero];
                nums[lastNonZero] = nums[i];
                nums[i] = temp;
                
                lastNonZero++;
            }
        }
    }
}