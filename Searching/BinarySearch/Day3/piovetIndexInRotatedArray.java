package Searching.BinarySearch.Day3;

public class piovetIndexInRotatedArray {
    public int findPivotElement(int[] nums){
       int n = nums.length;
       int start = 0;
       int end = n-1;
       int ans = -1;

       if(nums[start] < nums[end]){
            // If no effective rotation.
            return -1;
       } 

       // Binary search logic.
       while(start <= end){
            int mid = start + (end - start) / 2;

            if(nums[mid] <= nums[end]){
                // Move to left portion
                end = mid - 1;
            }else{
                // Store value in ans.
                ans = mid;
                // Move to right.
                start = mid + 1;
            }
       }
       return ans;
    }
    public static void main(String[] args) {
        
        int[] arr = {4, 5, 6, 7, 0, 1, 2};

        piovetIndexInRotatedArray obj = new piovetIndexInRotatedArray();
        int findIndex = obj.findPivotElement(arr);
        System.out.println("The index of pivot element : " + findIndex);

    }
}
