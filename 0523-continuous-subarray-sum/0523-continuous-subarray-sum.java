class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);

        int sum = 0;

        for(int i = 0; i < nums.length; i++){
            sum += nums[i];

            int x = sum % k;

            // if(x == 0 && sum >= 2) return true;

            if(map.containsKey(x)){
                int diff = i - map.get(x);
                if(diff >= 2) return true;
            }
            else{
                map.put(x, i);
            }
        }
        return false;
    }
}