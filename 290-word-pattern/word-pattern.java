class Solution {
    public boolean wordPattern(String pattern, String s) {
        char[] val = pattern.toCharArray();
        String[] arr = s.split(" ");
        if (arr.length != val.length) return false;
        HashMap<String, HashSet<Character>> map = new HashMap<>();
        HashMap<Character, HashSet<String>> rev = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            if (!map.containsKey(arr[i])) map.put(arr[i], new HashSet<>());
            if (!rev.containsKey(val[i])) rev.put(val[i], new HashSet<>());
            map.get(arr[i]).add(val[i]);
            rev.get(val[i]).add(arr[i]);
            if (map.get(arr[i]).size() > 1 || rev.get(val[i]).size() > 1) return false;
        }
        return true;
    }
}