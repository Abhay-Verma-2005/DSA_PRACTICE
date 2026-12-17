class Solution {
    public boolean isAnagram(String s, String t) {
        char[] s1 = t.toCharArray();
        Arrays.sort(s1);
        char[] s2 = s.toCharArray();
        Arrays.sort(s2);
        return Arrays.equals(s1, s2);
    }
}