# Time Complexity : O(log(n))
# Space Complexity : O(1)
# Did this code successfully run on Leetcode : Yes
# Any problem you faced while coding this : No

class Solution:
    def missingNumber(self, nums: list[int]) -> int:
        nums.sort()
        low, high = 0, len(nums) - 1

        while low <= high:
            mid = (low + high) // 2
            if nums[mid] != mid:
                high = mid - 1
            else:
                low = mid + 1

        return low