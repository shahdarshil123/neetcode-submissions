class Solution {
    public boolean isAnagram(String s, String t) {
        // Check the length of the two strings
        if(s.length() != t.length()){
            return false;
        }
        // Initialize the variables
        Map<Character, Integer> sCharMap = new HashMap();
        Map<Character, Integer> tCharMap = new HashMap();

        for(int i = 0; i < s.length(); i++){
            sCharMap.put(s.charAt(i), sCharMap.getOrDefault(s.charAt(i), 0)+1);
            tCharMap.put(t.charAt(i), tCharMap.getOrDefault(t.charAt(i), 0)+1);
        }

        if(sCharMap.equals(tCharMap)){
            return true;
        }

        return false;
    }
}
