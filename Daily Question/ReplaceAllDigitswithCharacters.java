class Solution {
    public String replaceDigits(String s) 
    {
     char[] arr = s.toCharArray();
     for(int i = 1; i < s.length() ; i = i+2)
     {
        int digit = arr[i] - '0';
        arr[i] = (char )(arr[i - 1] + digit);
     }
     return new String(arr);
    }
}
public class ReplaceAllDigitswithCharacters 
{
    public static void main(String[] args) 
    {
        Solution solution = new Solution();
        String s = "a1b2c3";
        String result = solution.replaceDigits(s);
        System.out.println("Result after replacing digits with characters: " + result);
    }
}
