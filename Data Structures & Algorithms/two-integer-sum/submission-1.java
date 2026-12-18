// class Solution {
//     public int[] twoSum(int[] nums, int target) {

//         int [] arr = new int [2];
//         for (int i = 0; i<nums.length-1; i++){
//             for (int j = i+1; j<nums.length; j ++ ){
//                 if (target == nums[i] + nums[j]){
//                     arr[0] = i;
//                     arr[1] = j;
//                 }
//             }
//         }
//         return arr;
        
//     }
// }
class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int com = target - nums[i];

            if (map.containsKey(com)) {
                return new int[]{map.get(com), i};
            }

            map.put(nums[i], i);
        }

        return new int[]{};
    }
}