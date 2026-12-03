class Solution {
    /**
     * @param {number[]} nums
     * @param {number} k
     * @return {number[]}
     */
    topKFrequent(nums, k) {
        const freqMap = new Map();
        const freq = Array.from({length: nums.length + 1},() => []);
        for(let i = 0; i < nums.length; i++){
            if(!freqMap.has(nums[i])){
                freqMap.set(nums[i],0)
            }
            freqMap.set(nums[i], freqMap.get(nums[i]) + 1);
        }

        for(const [key, count] of freqMap){
            freq[count].push(key);
        }

        const res = [];
        for(let i = freq.length-1; i > 0; i--){
            for(const n of freq[i]){
                res.push(n);
                if(res.length == k){
                    return res;
                }
            }
        }
        return res;
    }
}