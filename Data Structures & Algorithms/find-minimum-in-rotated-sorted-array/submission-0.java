class Solution {
    public int findMin(int[] nums) {
        //find pivot 
        //then search in first half then second

        int pivot = findpivot(nums);
        int ans = nums[pivot+1];
        return ans;


        
    }
    static int findpivot(int[] nums){
        int start = 0;
        int end = nums.length-1;

        while(start <= end){
            int mid = start + (end-start)/2;
            if(mid < end && nums[mid] > nums[mid+1] ){
                return mid;
            } else if ( start< mid && nums[mid] < nums[mid-1] ){
                return mid-1;
            } else if (nums[start] <= nums[mid] ) {
                start = mid +1;
            } else{
                end  = mid -1;
            }
        }
        return -1;
    }
}
