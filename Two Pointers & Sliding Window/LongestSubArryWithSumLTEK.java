class Soulution1
{
    public int LongestSubArryWithSumLTEK(int []arr , int k , int n)
    {
        int left = 0;
        int right = 0;
        int sum = 0;
        int maxlen = 0;
        while(right < n)
        {
            sum = sum + arr[right];
            while(sum > k && left <= right)
            {
                sum = sum - arr[left];
                left++;
            }
            if(sum <= k)
            {
                maxlen = Math.max(maxlen,right-left+1);
            }
            right++;
        }
        return maxlen;
    }
}
public class LongestSubArryWithSumLTEK 
{
    public static  void main(String...args)
    {
        int []arr = {2, 2, 100, 1, 1, 1};
        int n = arr.length;
        int k = 3;
        Soulution1 s = new Soulution1();
        System.out.println(s.LongestSubArryWithSumLTEK(arr , k , n));
    }    
}
