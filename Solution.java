class Solution {
    public int[] twoSum(int[] nums, int target) {
       
       Map<Integer, Integer> map = new HashMap<>();

       for(int i=0; i<nums.length; i++){
            // this is what is needed to be a pair
            int value = target-nums[i];
            // this is the key that we are looking for in the map to make a pair
            if(map.containsKey(value)){
                return new int[]{map.get(value),i}; // if found return the value which is the index and i;
            }
            map.put(nums[i],i); // if not keep adding in the map
       }
       return new int[]{-1,-1}; // will never reach this. Just to avoid error;
    }
}
