class Solution 
{
    public int maxArea(int[] height) 
    {
        int i = 0 ;
        int j = height.length-1;
        int maxwater = 0 ;

        while(i<j)
        {
            int area = Math.min(height[i] , height[j]) * (j-i);

            if(maxwater < area)
            {
                maxwater = area;
            }
            if(height[i] < height[j])
            {
                i++;
            }
            else if(height[j] < height[i])
            {
                j--;
            }
            else
            {
                i++;
            }

        }

        return maxwater;
        
    }
}