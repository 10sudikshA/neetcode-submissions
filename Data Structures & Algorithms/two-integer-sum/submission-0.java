class Solution {
    public int[] twoSum(int[] nums, int target) {

        HashMap<Integer, Integer> diffMap = new HashMap<>();

        int[] result = new int[2];

        for (int i = 0; i < nums.length; i++) {

            int complement = target - nums[i];

            if (!diffMap.containsKey(complement)) {

                diffMap.put(nums[i], i);

            } else {

                result[0] = diffMap.get(complement);
                result[1] = i;

                return result;
            }
        }

        return new int[]{};
    }
}