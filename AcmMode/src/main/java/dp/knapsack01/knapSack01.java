package dp.knapsack01;

public class knapSack01 {
    public static void main(String[] args){
        int W = 5;
        int[] weight = {1,2,3,4,5};
        int[] values = {6,7,8,9,10};
        System.out.println(maxValue(W,weight,values));
    }

    public static int maxValue(int W, int[] weight, int[] value){
        int n = weight.length;

        int[][] dp = new int[n+1][W+1];

        for ( int i = 1 ;i <= n; i++ ){
            for (int j = 1; j <= W; j++){
                if(j-weight[i-1] < 0){
                    dp[i][j] = dp[i-1][j];
                }else{
                    dp[i][j] = Math.max(dp[i-1][j],dp[i-1][j-weight[i-1]]+value[i-1]);
                }
            }
        }

        return dp[n][W];

    }
}
