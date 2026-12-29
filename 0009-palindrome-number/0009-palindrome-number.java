class Solution {
    public boolean isPalindrome(int x) {
        if(x<0){
            return false;
        }

        int n = x;
        int i = 0;
        int sum = 0;
        while(n>0){
            int d = n%10;
            sum = sum*10 + d;
            n = n/10;
            // System.out.println(d+" - "+sum+" - "+n);
        }
        if(sum == x){
            return true;
        }
        return false;
    }
}