class Solution 
{
    public int maxScore(int[] cardPoints, int k) 
    {
        int LeftSum = 0;
        int RightSum = 0;
        int MaxSum = 0;
        for(int i = 0 ; i < k ; i++)
        {
            LeftSum = LeftSum + cardPoints[i];
        }
        MaxSum = LeftSum;
        int rightidx = cardPoints.length - 1;
        for(int i = k-1 ; i >= 0 ; i--)
        {
            LeftSum = LeftSum - cardPoints[i];
            RightSum = RightSum + cardPoints[rightidx];
            rightidx--;
            MaxSum = Math.max(MaxSum , (LeftSum + RightSum));
        }
        return MaxSum;   
    }
}
public class MaxPointObtainFromCard 
{
    public static void main(String[] args) 
    {
        Solution solution = new Solution();
        int[] cardPoints = {1, 2, 3, 4, 5, 6, 1};
        int k = 3;
        int result = solution.maxScore(cardPoints, k);
        System.out.println("Maximum score obtainable from cards: " + result);
    }
}