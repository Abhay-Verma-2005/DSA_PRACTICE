class Solution {
    public String longestPalindrome(String s) {
        String ans="";
        int n=s.length();
        for(int i=0;i<s.length();i++){
            String even="";
            int l=i, r=i+1;
            while(l>=0 && r<n && s.charAt(l)==s.charAt(r)){
                even=s.charAt(l)+even+s.charAt(r);
                l--;
                r++;
            }
            if(even.length()> ans.length()) ans= even;
            String odd=""+s.charAt(i);
            l=i-1;
            r=i+1;
            while(l>=0 && r<n && s.charAt(l)==s.charAt(r)){
                odd=s.charAt(l)+odd+s.charAt(r);
                l--;
                r++;
            }
            if(odd.length()> ans.length()) ans= odd;
        }
        return ans;
    }
}