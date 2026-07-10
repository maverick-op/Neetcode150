// 49. Group Anagrams
// Solved
// Medium
// Topics
// premium lock icon
// Companies
// Given an array of strings strs, group the anagrams together. You can return the answer in any order.

 

// Example 1:

// Input: strs = ["eat","tea","tan","ate","nat","bat"]

// Output: [["bat"],["nat","tan"],["ate","eat","tea"]]

// Explanation:

// There is no string in strs that can be rearranged to form "bat".
// The strings "nat" and "tan" are anagrams as they can be rearranged to form each other.
// The strings "ate", "eat", and "tea" are anagrams as they can be rearranged to form each other.
// Example 2:

// Input: strs = [""]

// Output: [[""]]

// Example 3:

// Input: strs = ["a"]

// Output: [["a"]]

 

// Constraints:

// 1 <= strs.length <= 104
// 0 <= strs[i].length <= 100
// strs[i] consists of lowercase English letters.



                                                                                              // SOLUTION

//Approach : We will use hashmap to store the value of the anagram we will store it as sorting the sring it will be same 
// For eg : aet -> eat,tea,ate
//          atn -> tan,nat

// Pattern topic -> Hashmap 
// Time complexity - > O(m*nlogn)

  class Solution {
    public List<List<String>> groupAnagrams(String[] s) {
        
        List<List<String>> ans = new ArrayList<>();

        HashMap<String,List<String>> mp = new HashMap<>();

        for(String word : s)
        {
            
            char[] c = word.toCharArray();       //convert string to char
            Arrays.sort(c);                      // sorted the characters

            String sorted_word = new String(c);  // store the sorted char in new string

            if(!mp.containsKey(sorted_word))            // check if sorted word is in map or not
            {
                mp.put(sorted_word, new ArrayList<>());   // if not present then we need to put it in map
            }

            mp.get(sorted_word).add(word);  // add corresponding value in the map with the key
        }

        ans.addAll(mp.values());    // add all list of value to the ans

        return ans;
    }
}
