class Solution 
{
    public void reverseString(char[] s) 
    {
        //Pointers 

        int i = 0 ;
        int j = s.length-1 ;

        while(i<j)
        {
            //Swapping 

            char temp = s[i];

            s[i] = s[j];
            s[j] = temp ; 

            //Updating Values

            i++;
            j--;
        }        
    }
}