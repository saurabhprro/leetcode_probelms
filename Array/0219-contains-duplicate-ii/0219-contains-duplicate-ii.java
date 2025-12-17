class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        int a;
        int b;
        HashMap<Integer,Integer> seen=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(seen.containsKey(nums[i])){
                int preindex=seen.get(nums[i]);
                    if(i-preindex<=k){
                        return true;
                    }

            }
            seen.put(nums[i],i);
        }
        return false;

    }
}