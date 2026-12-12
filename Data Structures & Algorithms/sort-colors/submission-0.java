
class Solution {
    public void sortColors(int[] nums) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }
        
        int idx = 0;
        for (int color = 0; color <= 2; color++) {
            int count = freq.getOrDefault(color, 0);
            for (int i = 0; i < count; i++) {
                nums[idx++] = color;
            }
        }
    }
}