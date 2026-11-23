class Solution {
public:
    int t[101]; // Array size 101 works for LeetCode's constraint (nums.length <= 100)

    int solve(vector<int>& nums, int i, int& n) {
        if (i >= n) return 0;
        if (t[i] != -1) return t[i];

        int take = nums[i] + solve(nums, i + 2, n);
        int skip = solve(nums, i + 1, n);

        return t[i] = max(take, skip);
    }

    int rob(vector<int>& nums) {
        int n = nums.size();
        memset(t, -1, sizeof(t)); // Initialize memoization array with -1
        return solve(nums, 0, n);
    }
};
