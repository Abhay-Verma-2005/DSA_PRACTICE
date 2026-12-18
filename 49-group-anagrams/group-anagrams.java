class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,ArrayList<String>> map = new HashMap<>();
        for(String str: strs){
            char[] p=str.toCharArray();
            Arrays.sort(p);
            String item = new String(p);
            if(!map.containsKey(item)){
                map.put(item, new ArrayList<>());
            }
            map.get(item).add(str);
        }
        return new ArrayList<>(map.values());
    }


}