class Solution {
    public int removeElement(int[] nums, int val) {
        List<Integer> l = new ArrayList<>();
        for(int i=0; i<nums.length; i++){
            l.add(nums[i]);
        }
        l.removeIf(n->n==val);
        int j=0;
        for(int i :l){
            nums[j]=i;
            j++;
        }
        return j;
    }
}