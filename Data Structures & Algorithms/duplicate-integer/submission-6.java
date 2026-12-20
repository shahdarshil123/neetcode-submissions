class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> charSet = new HashSet<Integer>();

        for(int i = 0; i < nums.length; i++){
            if(charSet.contains(nums[i])){
                return true;
            }
            charSet.add(nums[i]);
        }

        return false;
    }
}