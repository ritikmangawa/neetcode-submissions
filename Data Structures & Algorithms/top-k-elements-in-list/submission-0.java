class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < nums.length; i++){
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);

        }
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> a[1]- b[1]);
        for(int key : map.keySet()){
            minHeap.add(new int[] {key, map.get(key)});

            if(minHeap.size() > k){
                minHeap.poll();
            }

        }
        int[] result = new int[k];
        int i = 0;
        while(minHeap.size() > 0){
            result[i] = minHeap.poll()[0];
            i++;
        }
        return result;
        
    }
}
// class Solution {
//     public int[] topKFrequent(int[] nums, int k) {
//         HashMap<Integer, Integer> map = new HashMap<>();
//         for (int num : nums){
//             map.put(num, map.getOrDefault(num, 0) + 1);
//         }
//         PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> a[1] - b[1] );

//         for (int key : map.keySet()){
//             minHeap.add(new int[]{key, map.get(key)});

//             if(minHeap.size() > k) {
//                 minHeap.poll();
//             }
//         }
//         int[] result = new int[k];
//         int i = 0;
//         while (!minHeap.isEmpty()) {
//             result[i] = minHeap.poll()[0];
//             i++;
//         }
//         return result;
        
//     }
// }