class Solution {
    public int[] sortArrayByParityII(int[] nums) {
        int evenIndex = 0, oddIndex = 1;
        int n = nums.length;
        int[] result = new int[n];

        for (int num : nums) {
            if (num % 2 == 0) {  // If the number is even
                result[evenIndex] = num;
                evenIndex += 2;
            } else {  // If the number is odd
                result[oddIndex] = num;
                oddIndex += 2;
            }
        }
        return result;
    }
}
