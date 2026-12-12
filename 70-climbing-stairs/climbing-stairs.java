class Solution {
    public int climbStairs(int n) {
       int m = 1;
       int o = 2;
       for(int i = 2; i< n;i++ ){
        if(i%2==0){
            m = m+o;
        }
        else{
            o = m+o;
        }
       }
       if(n%2==0){
        return o;
       }
       else{
        return m;
       }
    }
}