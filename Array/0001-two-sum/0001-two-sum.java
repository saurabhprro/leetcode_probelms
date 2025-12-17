class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] res=new int[2];
        HashMap<Integer,Integer> mp=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int complement=target-nums[i];
            if(mp.containsKey(complement)){
                res[0]=mp.get(complement);
                res[1]=i;
                //System.gc();
                return res;

            }
            mp.put(nums[i],i);
        }
        return res;
    }
}