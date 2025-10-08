import java.util.HashMap;

class Sum {
    public static int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>(); // number -> index
        
        for (int i = 0; i < nums.length; i++) {
            int diff = target - nums[i];
            
            // If the difference is already in the map, return the pair of indices
            if (map.containsKey(diff)) {
                return new int[] { map.get(diff), i };
            }
            
            // Store the number with its index
            map.put(nums[i], i);
        }
        
        return new int[] {}; // in case no solution is found
    }

    public static void main(String[] args) {
        int[] nums = {2, 7, 11, 15};
        int target = 9;
        
        int[] result = twoSum(nums, target);
        
        System.out.println("[" + result[0] + ", " + result[1] + "]");
    }
}
