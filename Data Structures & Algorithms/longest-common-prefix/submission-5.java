class Solution {
    public String longestCommonPrefix(String[] strs) {
        int minLength = strs[0].length();

        for(String str: strs){
            minLength = Math.min(str.length(), minLength);
        }

        StringBuilder sb = new StringBuilder();

        for(int i = 0; i < minLength; i++){
            char ch = strs[0].charAt(i);
            for(int j = 0; j < strs.length; j++){
                if(strs[j].charAt(i) != ch){
                    return sb.toString();
                }
            }
            sb.append(ch);
        }
        return sb.toString();
    }
}