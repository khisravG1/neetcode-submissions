class Solution {
    public int[] getConcatenation(int[] nums) {
        int[] newNums;
        int numsSize = 0;
        
        for(int num : nums)
        {
            numsSize++;
        }
        int newSize = numsSize * 2;
        int difference = newSize - numsSize;
        
        newNums = new int[newSize];

        for(int i = 0; i < numsSize; i++)
        {
            newNums[i] = nums[i];
        }

        for(int i = numsSize; i < newSize; i++)
        {
            newNums[i] = nums[i - difference];
        }
        
        return newNums;
    }
}