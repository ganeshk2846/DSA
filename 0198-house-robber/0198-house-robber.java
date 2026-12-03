class Solution {
    public int rob(int[] nums) {
        int n=nums.length;
        if(n==1)
            return nums[0];

        nums[1] = Math.max(nums[0], nums[1]);
        for(int i=2;i<n;i++)
        {
            if(nums[i]+nums[i-2]>nums[i-1])
                nums[i] += nums[i-2];
            else
                nums[i] = nums[i-1];
        }

        return nums[n-1];
    }
}