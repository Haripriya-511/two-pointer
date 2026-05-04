public class ValidPalindorme2 {
    public boolean validPalindrome(String s) {
        int n=s.length();
        if(n==1 || n==2) return true;
        int l=0;
        int r=n-1;
        while(l<r){
            if(s.charAt(l)!=s.charAt(r))
            {
                return isPal(s,l+1,r) || isPal(s,l,r-1);
            }
            l++;
            r--;
        }
        return true;
    }
    public boolean isPal(String s,int left,int right){
        while(left<right){
            if(s.charAt(left)!=s.charAt(right))
                return false;
            left++;
            right--;
        }
        return true;
    }
}
