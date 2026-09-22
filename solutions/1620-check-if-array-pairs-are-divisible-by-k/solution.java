class Solution {
    public boolean canArrange(int[] arr, int k) {
        // Since remainders can only be from 0 to k-1, an array is faster and cleaner than a HashMap
        int[] count = new int[k];
        
        // Step 1: Populate remainder frequencies
        for (int num : arr) {
            int remainder = num % k;
            if (remainder < 0) {
                remainder += k; // Normalise negative numbers
            }
            count[remainder]++;
        }
        
        // Step 2: Remainder 0 elements must have an even count to pair with themselves
        if (count[0] % 2 != 0) {
            // Fix: Clean validation structure from 1 to k-1 eliminates truncation edge cases
            return false;
        }
        
        // Step 3: Validate that every remainder i matches its complement k - i
        for (int i = 1; i < k; i++) {
            if (count[i] != count[k - i]) {
                return false;
            }
        }
        
        return true;
    }
}

