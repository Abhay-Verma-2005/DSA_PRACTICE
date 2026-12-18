class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, ArrayList<String>> map = new HashMap<>();
        for (String str : strs) {
            String item = sortBy(str);
            if (!map.containsKey(item)) {
                map.put(item, new ArrayList<>());
            }
            map.get(item).add(str);
        }
        return new ArrayList<>(map.values());
    }

    public String sortBy(String s) {
        int[] freq = new int[26];

        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < 26; i++) {
            for (int j = 0; j < freq[i]; j++) {
                ans.append((char) (i + 'a'));
            }
        }
        return ans.toString();
    }

}