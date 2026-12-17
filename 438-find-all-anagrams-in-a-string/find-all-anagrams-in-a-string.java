class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        ArrayList<Integer> ans= new ArrayList<>();
        int[] freq= new int[26];
        if (s.length() < p.length()) return ans;
        for(char ele:p.toCharArray()){
            freq[ele-'a']++;    
        }
        for(int i=0;i<p.length();i++){
            freq[s.charAt(i)-'a']--;
        }
        for(int i=p.length();i<s.length();i++){
            if(check(freq)) ans.add(i-p.length());
            freq[s.charAt(i)-'a']--;
            freq[s.charAt(i-p.length())-'a']++;
        }
        if (check(freq)) ans.add(s.length() - p.length());
        return ans;
    }
    public boolean check(int[] arr){
        for(int ele:arr){
            if(ele!=0) return false;
        }
        return true;
    }
}