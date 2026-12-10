class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;

        int[] dp = new int[n];

        for(int i = n-2;i >= 0;i--){
            int j= i+1;
            while( j < n &&  temperatures[j] <= temperatures[i]){
            if(dp[j] == 0){
                j = n;
                break;
            }
            j += dp[j];
        }

        if(j <n) {
            dp[i] = j - i;
        }
    }
   return dp;
}
}
