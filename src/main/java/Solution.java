class Solution {
    public int countMajoritySubarrays(int[] nums, int target) {
        int n = nums.length;
        int[] ps = new int[n];
        ps[0] = nums[0] == target ? 1 : 0;
        for (int i = 1; i < n; i++) {
            ps[i] = ps[i - 1];
            ps[i] += nums[i] == target ? 1 : 0;
        }
        int res = 0;
        for (int i = 0; i < n; i++) {

            for (int j = i; j >= 0; j--) {
                int c = ps[i];
                if (j != 0) {
                    c -= ps[j - 1];

                }
                if (c > (i - j + 1) / 2) {
                    res++;
                }
            }
        }
        //System.out.println(Arrays.toString(ps));

        return res;

    }
}