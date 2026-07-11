// Top K Frequent Elements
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
 

// Follow up: Your algorithm's time complexity must be better than O(n log n), where n is the array's size.

                                                                                                            // SOLUTION 


Approach: we are creating a bucket of frequency as the highest frequency will be the array size so we will be storing the value to the corresponding frequency 

  For eg: nums = [1,1,1,2,2,3], k = 2
                  1 freq -> 3
                  2 freq -> 2
                  3 freq -> 1

  how it will store 

  bucuket ->        0 1 2 3 4 5 6  (It shows frequency)
  array values ->   0 3 3 1 0 0 0  (It shows the exact value)
                    <------------   We will move in this direction and when we get k value means 2 value we will exit




class Solution {
    public int[] topKFrequent(int[] a, int k) {
        
        int n = a.length;

        int[] ans = new int[k];

        HashMap<Integer,Integer> mp = new HashMap<>();

        for(int i=0; i<n; i++)
        {
            mp.put(a[i],mp.getOrDefault(a[i],0)+1);
        }

        List<Integer>[] bucket =new ArrayList[n+1];

        for(int num : mp.keySet())
        {
            int freq = mp.get(num);

            if(bucket[freq] == null)
            {
                bucket[freq] = new ArrayList<>();
            }

            bucket[freq].add(num);
        }

        int index = 0;

        for(int i=bucket.length-1; i>=0 && index<k; i--)
        {
            if(bucket[i] != null)
            {
                for(int num : bucket[i])
                {
                    ans[index++] = num;

                    if(index==k)
                    {
                        break;
                    }
                }
            }
        }

        return ans;
    }
}
