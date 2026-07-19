class Solution {
    Integer[][][][] dp;
    public int numDupDigitsAtMostN(int n) {
        String s = String.valueOf(n);
        int num = n;
        n = s.length();

        dp = new Integer[n + 1][2][2][1024];
        return num - f(s, 0, 1, 1, 0);
    }

    private int f(String s, int pos, int tight, int lz, int mask){
        if(pos == s.length()){
            return lz == 1 ? 0 : 1;
        }

        if(dp[pos][tight][lz][mask] != null)
            return dp[pos][tight][lz][mask];

        int limit = tight == 1 ? s.charAt(pos) - '0' : 9;
        int ans = 0;

        for(int i=0; i<=limit; i++){
            //currently all we have is 0000(pos) --> we don't have any legit digits
            if(lz == 1){

                //still zero.. i.e. leading zero still will be 1
                //tight bit always stays as (tight == 1 && currDigit == limit) ? 1 : 0 
                if(i == 0){
                    ans = ans + f(s, pos + 1, (tight == 1 && i == limit) ? 1 : 0, 1, mask);
                }
                else{
                    //check if current digit is taken.. using bitmask.. if 0001000 & currDigit = 3.. then currDigit 3 is already taken.. hence the if condition rules out this branch
                    int checkmask = (mask >> i) & 1;
                    if(checkmask == 0){
                        ans = ans + f(s, pos + 1, (tight == 1 && i == limit) ? 1 : 0, 0, (mask | 1 << i));
                    }
                } 
            }

            else{
                int checkmask = (mask >> i) & 1;
                if(checkmask == 0){
                    ans = ans + f(s, pos + 1, (tight == 1 && i == limit) ? 1 : 0, 0, (mask | 1 << i));
                }
            }
        }

        return dp[pos][tight][lz][mask] = ans;
    }
}
