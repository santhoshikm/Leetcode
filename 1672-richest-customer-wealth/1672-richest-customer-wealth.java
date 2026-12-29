class Solution {
    public int maximumWealth(int[][] accounts) {
        int m=accounts.length;
        int n=accounts[0].length;
        int max = 0;
        for(int i=0;i<m;i++){
            int c = 0;
            for(int j=0;j<n;j++){
                c = c + accounts[i][j];
            }
            if(c>max){
                max = c;
            }
        }
        return max;
    }
}