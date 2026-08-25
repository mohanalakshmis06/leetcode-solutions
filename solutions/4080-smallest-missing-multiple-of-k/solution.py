class Solution:
    def missingMultiple(self, a: List[int], k: int) -> int:
        return min({*range(k,201,k)}-{*a})
