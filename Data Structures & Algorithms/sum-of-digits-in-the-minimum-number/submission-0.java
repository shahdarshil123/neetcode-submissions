class Solution {
    public int sumOfDigits(int[] nums) {
        int smallest = nums[0];
        for(int num: nums){
            if(num < smallest){
                smallest = num;
            }
        }

        int sum = 0;
        while(smallest > 0){
            int rem = smallest % 10;
            smallest = (int) smallest / 10;
            sum += rem;
        }
        
        return sum % 2 == 0 ? 1 : 0;
    }
}
