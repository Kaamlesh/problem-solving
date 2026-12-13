class Solution 
{
    public int lengthOfLongestSubstring(String s) 
{
        int hash[] = new int[256];
        for (int i = 0; i < 256; i++) 
	{
            hash[i] = -1;
        }
        int n = s.length(); 
        int left = 0;
        int right = 0;
        int maxlen = 0;        
        while (right < n) 
	{
		if (hash[s.charAt(right)] != -1) 
		{
                	if (hash[s.charAt(right)] >= left) 	
			{
                    		left = hash[s.charAt(right)] + 1; 
                	}
            	}
            maxlen = Math.max(right - left + 1, maxlen);
            hash[s.charAt(right)] = right; 
            right++;
        }        
        return maxlen;
    }
}
public class LengthofLongestSubStringWithoutnonrepeatingcharacter 
{
    public static void main(String[] args) 
    {
        Solution solution = new Solution();
        String s = "abcabcbb";
        int length = solution.lengthOfLongestSubstring(s);
        System.out.println("Length of the longest substring without repeating characters: " + length);
    }
}
