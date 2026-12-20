class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> strMap = new HashMap();

        for(String word: strs){
            int[] count = new int[26];
            for(char c: word.toCharArray()){
                count[c - 'a']++;
            }
            String key = Arrays.toString(count);
            strMap.putIfAbsent(key, new ArrayList<>());
            strMap.get(key).add(word);
        }

        return new ArrayList<>(strMap.values());
    }
}