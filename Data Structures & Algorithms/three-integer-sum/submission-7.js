class Solution {
    /**
     * @param {number[]} nums
     * @return {number[][]}
     */
    threeSum(nums) {
        nums.sort((a,b)=> a - b); // [-4,-1,-1,0,1,2]
        const result = [];
        for(let i = 0; i < nums.length-2; i++){
            if(i > 0 && nums[i] === nums[i-1]) continue;
            let j = i +1;
            let k = nums.length-1;

            while(j < k){
                const val = nums[i] + nums[j] + nums[k];
                if(val === 0){
                    result.push(Array.of(nums[i], nums[j], nums[k]));
                    while(j+1 < k && nums[j+1] === nums[j]){
                        j += 1; 
                    }
                    while(k-1 > j && nums[k-1] === nums[k]){
                        k -= 1;
                    }
                    j += 1;
                    k -= 1;
                }
                else if(val > 0){
                    k -= 1;
                }
                else{
                    j += 1;
                }
            }
        }

        return result;
    }
}