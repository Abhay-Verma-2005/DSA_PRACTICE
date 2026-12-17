class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int[] freq = new int[26];
        for(char chr:s1.toCharArray()){
            freq[chr-'a']++;
        }
        if(s2.length()<s1.length()) return false;
        for(int i=0;i<s1.length();i++){
            freq[s2.charAt(i)-'a']--;
        }
        for(int i=s1.length();i<s2.length();i++){
            if(check(freq)) return true; 
            freq[s2.charAt(i-s1.length())-'a']++;
            freq[s2.charAt(i)-'a']--;
        }
        return check(freq);
    }
    public static boolean check(int[] arr){
        for(int ele:arr){
            if(ele!=0) return false;
        }
        return true;
    }
}