class Solution {
    public int minimumAverageDifference(int[] nums) {
        /* 

        2 5 3 9 5 3

        0 1 2 3 4 5 

        2 7 10 19 24 27
        29 27 20 17 8 3

        3 2 

        */

        long[] pre = new long[nums.length];
        long[] suf = new long[nums.length];

        pre[0] = nums[0];
        suf[nums.length - 1] = nums[nums.length - 1];

        for (int i = 1; i < nums.length; i++) pre[i] = pre[i - 1] + nums[i];
        for (int i = nums.length - 2; i >= 0; i--) suf[i] = nums[i] + suf[i + 1];

        int min = 0;
        long[] avg = new long[nums.length];

        for (int i = 0; i < nums.length; i++) {
            long left;
            try {
                left = pre[i] / (i + 1);
            } catch (Exception e) {
                return 0;
            }
            long right = i == nums.length - 1 ? 0 : suf[i + 1] / (nums.length - i - 1);

            avg[i] = Math.abs(left - right);
        }

        for (int i = 0; i < nums.length; i++) {
            if (avg[i] < avg[min]) min = i;
        }
        return min;
    }
}
