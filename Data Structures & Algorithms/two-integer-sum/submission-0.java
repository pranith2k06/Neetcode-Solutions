class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] arr = new int[2];
        HashMap<Integer, Integer> hm = new HashMap<>();
        int n = nums.length;
        for(int i=0; i<n; i++){
            int val =target - nums[i];
            if(hm.containsKey(val) && hm.get(val)!=i){
                arr[0] = hm.get(val);
                arr[1] = i;
                break;
            }
            hm.put(nums[i],i);
        }
        return arr;
    }
}