class Solution 
{
    public boolean backspaceCompare(String s, String t) 
    {
        return actualString(s).equals(actualString(t));  
    }

    public String actualString(String input)
    {
        StringBuilder a = new StringBuilder();

        for(int i = 0 ; i<input.length() ; i++)
        {
           if(input.charAt(i)=='#')
           { 
               if(a.length()>0)
               {
                    a.deleteCharAt(a.length()-1);
               }
           }
           else
           {
                a.append(input.charAt(i)); 
           }
        }

        String s1 = a.toString();
        return s1;
    }
}