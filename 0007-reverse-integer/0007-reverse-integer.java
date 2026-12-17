class Solution {
    public int reverse(int n) {
        boolean boolo=n>0 ? true : false;
        n=Math.abs(n);
        int sum=0;
        while(n>0){
            int rem=n%10;
            n/=10;
            if(sum>Integer.MAX_VALUE/10 || sum==Integer.MAX_VALUE/10 && rem>7) return 0;
            sum=(sum*10)+rem;
        }
        if(!(boolo)) sum=sum*(-1);
        return sum;
    }
}