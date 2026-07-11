// 238. Product of Array Except Self
// Solved
// Medium
// Topics
// premium lock icon
// Companies
// Hint
// Given an integer array nums, return an array answer such that answer[i] is equal to the product of all the elements of nums except nums[i].

// The product of any prefix or suffix of nums is guaranteed to fit in a 32-bit integer.

// You must write an algorithm that runs in O(n) time and without using the division operation.

 

// Example 1:

// Input: nums = [1,2,3,4]
// Output: [24,12,8,6]
// Example 2:

// Input: nums = [-1,1,0,-3,3]
// Output: [0,0,9,0,0]
 

// Constraints:

// 2 <= nums.length <= 105
// -30 <= nums[i] <= 30
// The input is generated such that answer[i] is guaranteed to fit in a 32-bit integer.
 

// Follow up: Can you solve the problem in O(1) extra space complexity? (The output array does not count as extra space for space complexity analysis.)

                                                                                                                    //SOLUTION

//Approach: We will take the prefix of muliplation and suffix of muliplication and then take the final result by multiplyiong the corresponding products
//Pattern : Prefix sum


class Solution {
    public int[] productExceptSelf(int[] a) {
        
        int n = a.length;

        int[] ans = new int[n];
        int[] pref = new int[n];
        int[] suff = new int [n];

        pref[0] = 1;
        suff[n-1] = 1;

        for(int i=1; i<n; i++)
        {
            pref[i] = pref[i-1]*a[i-1];
        }

        for(int i=n-2; i>=0; i--)
        {
            suff[i] = suff[i+1]*a[i+1];
        }

        for(int i=0; i<n; i++)
        {
            ans[i] = pref[i]*suff[i];
        }

        return ans;
    }
}
