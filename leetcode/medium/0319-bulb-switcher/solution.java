class Solution {
    public int bulbSwitch(int n) {
        //if(n == 1){return 1;}
         int count = 0;
        // for (int i = 1; i < n; i++){
        //     for(int j = i+1; j <= n; j++)
        //     if(i*j==n){
        //         count++;
        //     }
        
        for(long i = 1; i <= n; i++){
            if(i*i <= n)
                count++;
            }
            return count;
        }
    }
