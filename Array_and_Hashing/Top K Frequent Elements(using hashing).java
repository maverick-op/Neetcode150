// 347. Top K Frequent Elements
// Solved
// Medium
// Topics
// premium lock icon
// Companies
// Given an integer array nums and an integer k, return the k most frequent elements. You may return the answer in any order.

 

// Example 1:

// Input: nums = [1,1,1,2,2,3], k = 2

// Output: [1,2]

// Example 2:

// Input: nums = [1], k = 1

// Output: [1]

// Example 3:

// Input: nums = [1,2,1,2,1,2,3,1,3,2], k = 2

// Output: [1,2]

 

// Constraints:

// 1 <= nums.length <= 105
// -104 <= nums[i] <= 104
// k is in the range [1, the number of unique elements in the array].
// It is guaranteed that the answer is unique.


                                                                                                 // SOLUTION


class Solution {
    public int[] topKFrequent(int[] a, int k) {
        
        int n = a.length;
        int[] ans = new int[k];

        HashMap<Integer,Integer> mp = new HashMap<>();

        for(int i=0 ; i<n; i++)
        {
            mp.put(a[i],mp.getOrDefault(a[i],0)+1);
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>((c,d) -> (d[1]-c[1])); //A comparator compares two elements.  c = [1,3]   consider it like a method comparing and returning the highest value
                                                                                                                 // d = [2,5]

        for(int num : mp.keySet())
        {
            pq.add(new int[]{num,mp.get(num)});
        }

        for(int i=0; i<k; i++)
        {
            ans[i] = pq.poll()[0];
        }

        return ans;


    }
}
