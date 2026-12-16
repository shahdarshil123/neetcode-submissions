class Solution:
    def search(self, nums: List[int], target: int) -> int:
        # check the half is sorted or not and then if the target is present or not
        # [1,2,3,4,5,6]  [5,6,1,2,3,4]
        # Initialize the variables below
        n = len(nums)
        left = 0
        right = n - 1


        # run binary search
        while left <= right:
            mid = left + (right - left) // 2
            if nums[mid] == target:
                return mid

            # check the left half and if its sorted
            if nums[mid] >= nums[left]:
                if nums[left] <= target < nums[mid]:
                    right = mid - 1
                else:
                    left = mid + 1
            # the right half is sorted
            else:
                if nums[mid] < target <= nums[right]:
                    left = mid + 1
                else:
                    right = mid - 1
        
        return -1
                
