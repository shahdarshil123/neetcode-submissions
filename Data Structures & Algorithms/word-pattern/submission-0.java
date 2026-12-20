class Solution {
    public boolean wordPattern(String pattern, String s) {
        Map<Character, String> charMap = new HashMap<>();
        Map<String, Character> wordMap = new HashMap<>();

        String[] sArr = s.split(" ");
        if(sArr.length != pattern.length()){
            return false;
        }

        for(int i = 0; i < pattern.length(); i++){
            if(charMap.containsKey(pattern.charAt(i)) && wordMap.containsKey(sArr[i])){
                if(!charMap.get(pattern.charAt(i)).equals(sArr[i]) || wordMap.get(sArr[i]) != pattern.charAt(i)){
                    return false;
                }
            } 
            else if((charMap.containsKey(pattern.charAt(i)) && !wordMap.containsKey(sArr[i])) || (!charMap.containsKey(pattern.charAt(i)) && wordMap.containsKey(sArr[i]))
            ){
                return false;
            }
            else{
                charMap.put(pattern.charAt(i), sArr[i]);
                wordMap.put(sArr[i], pattern.charAt(i));
            }
        }
        return true;
    }
}