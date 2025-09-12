class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> somenums = new HashSet<>();

        for(int i:nums){
            if(somenums.contains(i)){
                return true;
            }
            somenums.add(i);
        }
        return false;
    }
}