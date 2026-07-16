class Solution(object):
    def findDisappearedNumbers(self, nums):
        """
        :type nums: List[int]
        :rtype: List[int]
        """
        # Step 1: Mark present numbers as negative
        for num in nums:
            idx = abs(num) - 1
            if nums[idx] > 0:
                nums[idx] = -nums[idx]
            
    # Step 2: Collect all indices that are still positive
        return [i + 1 for i in range(len(nums)) if nums[i] > 0]
