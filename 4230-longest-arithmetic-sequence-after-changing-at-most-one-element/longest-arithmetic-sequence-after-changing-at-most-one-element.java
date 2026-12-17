class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        int[] leftLen = new int[n];
        long[] leftDiff = new long[n];
        leftLen[0] = 1;

        int[] rightLen = new int[n];
        long[] rightDiff = new long[n];
        rightLen[n - 1] = 1;

        int res = 2;

        // Longest arithmetic subarray ending at index i (moving left to right)
        for (int i = 1; i < n; i++) {
            long diff = (long) nums[i] - nums[i - 1];
            if (i >= 2 && leftDiff[i - 1] == diff) {
                leftLen[i] = leftLen[i - 1] + 1;
            } else {
                leftLen[i] = 2;
            }
            leftDiff[i] = diff;
            res = Math.max(res, leftLen[i]);
        }

        // Longest arithmetic subarray starting at index i (moving left to right)
        for (int i = n - 2; i >= 0; i--) {
            long diff = (long) nums[i + 1] - nums[i];
            if (i + 2 < n && rightDiff[i + 1] == diff) {
                rightLen[i] = rightLen[i + 1] + 1;
            } else {
                rightLen[i] = 2;
            }
            rightDiff[i] = diff;
            res = Math.max(res, rightLen[i]);
        }

        // Try replacing nums[i] at each index i
        for (int i = 0; i < n; i++) {
            // Change nums[i] to extend the subarray ending at i - 1
            if (i > 0) {
                res = Math.max(res, Math.min(n, leftLen[i - 1] + 1));
            }

            // Change nums[i] to extend the subarray starting at i + 1
            if (i + 1 < n) {
                res = Math.max(res, Math.min(n, rightLen[i + 1] + 1));
            }

            // Change nums[i] to bridge left (ending at i - 1) and right (starting at i + 1)
           if (i > 0 && i + 1 < n) {
    long span = (long) nums[i + 1] - nums[i - 1];
    if (span % 2 == 0) {
        long target = span / 2;

        // Elements from the left side included in the bridged subarray
        int leftCount = (i >= 2 && leftDiff[i - 1] == target) ? leftLen[i - 1] : 1;

        // Elements from the right side included in the bridged subarray
        int rightCount = (i + 2 < n && rightDiff[i + 1] == target) ? rightLen[i + 1] : 1;

        // leftCount + 1 (the replaced nums[i]) + rightCount
        res = Math.max(res, leftCount + 1 + rightCount);
    }
           }
       
    }
     return res;
    }
}