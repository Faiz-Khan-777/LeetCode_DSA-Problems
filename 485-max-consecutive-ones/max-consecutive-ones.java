class Solution 
{
    public int findMaxConsecutiveOnes(int[] nums) 
    {
        int r = 0 ;
        int maxOnes = 0 ;
        int count = 0 ;

        while(r<nums.length)
        {
             if(nums[r] == 1)
            {
                r++;
                count ++;
            }
            else if(nums[r] == 0)
            {
                r++;
                count = 0 ;
            }
            maxOnes = Math.max(maxOnes,count);          
        }
        return maxOnes;
    }
}