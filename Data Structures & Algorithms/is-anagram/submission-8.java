class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }

        int[] sArr = new int[26];
        int[] tArr = new int[26];

        for(int i = 0; i < s.length(); i++){
            sArr[(int)s.charAt(i) - 97]++;
            tArr[(int)t.charAt(i) - 97]++;
        }

        if(Arrays.equals(sArr, tArr)){
            return true;
        }

        return false;

    }
}
