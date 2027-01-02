class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums) {

        // allNums array stores how many times each number appears.
        int[] allNums = new int[101];


        // this is resultant array; res[i] is a count of numbers strictly smaller than nums[i].
        int[] res = new int[nums.length];


        // Count the occurrences of each number in nums array & store their count in allNums array.
        for (int i = 0; i < nums.length; i++) {
            allNums[nums[i]]++;
        }


        // Calculate the total count of numbers up to each value.
        for (int i = 1; i < 101; i++) {
            allNums[i] = allNums[i] + allNums[i - 1];
        }


        // Compute result
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                // If value is 0, no smaller numbers exist
                res[i] = 0;
            } else {
                // Otherwise, count of numbers strictly less than nums[i]
                res[i] = allNums[nums[i] - 1];
            }
        }

        return res;
    }
}
