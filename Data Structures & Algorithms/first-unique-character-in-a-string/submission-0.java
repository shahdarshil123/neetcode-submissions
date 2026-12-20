class Solution {
    public int firstUniqChar(String s) {
        Map<Character, Integer> sMap = new HashMap();

        for(int i = 0; i < s.length(); i++){
            sMap.put(s.charAt(i), sMap.getOrDefault(s.charAt(i), 0)+1);
        }

        for(int i = 0; i < s.length(); i++){
            if(sMap.get(s.charAt(i)) == 1){
                return i;
            }
        }

        return -1;
    }
}