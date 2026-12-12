class Solution {
    public int climbStairs(int n) {
       int m = 1;
       int o = 2;
       int c = 0;
       if(n==1||n==2){
        return n;
       }
       else{
       for(int i = 2; i< n;i++ ){
            c = m+o;
            m = o;
            o = c;
       }
       return c;
       }
    }
}