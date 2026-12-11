class Solution {
    public boolean isPalindrome(int x) {
        if(x < 0) return false;
        int temp = x;
        int s = 0;
        while(x>0)
        {
           int rem = x % 10;
           s = s * 10 + rem;
           x = x/10;
        }
        if(s==temp)
        {
            return true;
        }
        else 
        {
            return false;
        }
    }
}