class Solution
{
    int MaxSuminSubArrayWithWindowSizeK(int arr[], int k , int n)
    {
        int sum =0;
        int maxsum = 0;
        int left = 0;
        int right = k-1;
        for(int i = 0 ; i <= right ; i++)
        {
            // System.out.print(arr[i] + " ");
            sum = sum + arr[i];
        }
        while(right < n-1)
        {
            sum = sum - arr[left];
            left++;
            right++;
            sum = sum + arr[right];
            maxsum = Math.max(maxsum , sum);
        }
        return maxsum;
    }
}
public class MaxSuminSubArrayWithWindowSizeK
{
    public static void main(String...args)
    {
        int []arr = {1,2,3,4,5,6,7,8,9};
        int k = 3;
        Solution s = new Solution();
        System.out.println(s.MaxSuminSubArrayWithWindowSizeK(arr , k , arr.length));
        //System.out.println("Kaamlesh");
    }
}