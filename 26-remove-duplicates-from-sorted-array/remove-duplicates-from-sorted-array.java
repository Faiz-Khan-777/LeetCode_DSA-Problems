class Solution 
{
    public int removeDuplicates(int[] nums) 
    {
        int i = 0;
        int j = 1;
        int count = 0;

        while(j<nums.length)
        {
            if(nums[i]==nums[j])
            {
                j++;
            }

            else
            {
                i++;
                nums[i]=nums[j];
                j++;
                count ++;
            }
        }

        return count+1 ;    
    }
}