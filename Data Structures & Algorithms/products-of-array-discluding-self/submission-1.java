class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] preFix = new int[n];
        int[] postFix = new int[n];
        int[] ans = new int[n];

        // preFix[i] = product of all elements LEFT of i
        preFix[0] = 1;
        for (int i = 1; i < n; i++) {
            preFix[i] = preFix[i - 1] * nums[i - 1];
        }

        // postFix[i] = product of all elements RIGHT of i
        postFix[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            postFix[i] = postFix[i + 1] * nums[i + 1];
        }

        // answer = left product × right product
        for (int i = 0; i < n; i++) {
            ans[i] = preFix[i] * postFix[i];
        }

        return ans;
    }
}