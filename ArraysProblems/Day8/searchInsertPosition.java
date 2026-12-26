// package ArraysProblems.Day8;

public class searchInsertPosition {
    public int searchInsert(int[] nums, int target) {
        for(int i = 0; i < nums.length; i++){
            if(nums[i] == target){
                return i;
            }else if(nums[i] > target){
                return i;
            }
        }
        return nums.length;
    }
    public static void main(String[] args) {
        int[] arr = {1,3,5,6};
        int target = 7;
        searchInsertPosition obj = new searchInsertPosition();
        int result = obj.searchInsert(arr, target);
        System.out.println("Ouput is : " + result);
    }
}
