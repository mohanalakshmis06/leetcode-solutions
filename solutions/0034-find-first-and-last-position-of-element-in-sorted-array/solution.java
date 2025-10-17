class Solution {
    public int[] searchRange(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        int firstidx = -1;

        // Find first occurrence
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] == target) {
                firstidx = mid;
                high = mid - 1;
            } else if (arr[mid] > target)
                high = mid - 1;
            else
                low = mid + 1;
        }

        int secondidx = -1;
        low = 0;
        high = arr.length - 1;

        // Find last occurrence
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] == target) {
                secondidx = mid;
                low = mid + 1;
            } else if (arr[mid] > target)
                high = mid - 1;
            else
                low = mid + 1;
        }

        return new int[] { firstidx, secondidx };
    }
}
