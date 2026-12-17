class Solution {
    public String minWindow(String s, String t) {
        if (s.length() < t.length()) return "";

        int[] freq = new int [128];
        for(char ch: t.toCharArray()){
            freq[ch]++;
        }
        int l = 0;
        int siz = Integer.MAX_VALUE;
        int st = 0;
        for(int i=0;i<s.length();i++){
            char ch= s.charAt(i);
            freq[ch]--;
            while(check(freq)){
                if((i-l+1)<siz){
                    siz=(i-l+1);
                    st=l;
                }
                freq[s.charAt(l++)]++;
            }
        }
        if(siz==Integer.MAX_VALUE) return "";
        return s.substring(st,st+siz);

    }
    public static boolean check(int[] freq){
        for(int i=0;i<freq.length;i++){
            if(freq[i]>0) return false;
        }
        return true;
    }
}