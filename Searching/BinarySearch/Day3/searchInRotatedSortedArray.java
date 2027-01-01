package Searching.BinarySearch.Day3;

public class searchInRotatedSortedArray {

    // Find index of the largest element (pivot)
    public static int findIndexOfPivotElement(int[] nums) {

        int n = nums.length;
        int start = 0;
        int end = n - 1;

        if (n == 0 || nums[start] <= nums[end]) {
            return -1;
        }

        while (start <= end) {

            int mid = start + (end - start) / 2;

            if (mid < end && nums[mid] > nums[mid + 1]) {
                return mid;
            }

            if (mid > start && nums[mid] < nums[mid - 1]) {
                return mid - 1;
            }

            if (nums[mid] >= nums[start]) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }

        return -1;
    }

    // Normal binary search
    public static int binarySearch(int[] arr, int start, int end, int target) {

        while (start <= end) {

            int mid = start + (end - start) / 2;

            if (arr[mid] == target) {
                return mid;
            } else if (target > arr[mid]) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }

        return -1;
    }

    // Search in rotated sorted array
    public static int searchingPivot(int[] nums, int target) {

        int n = nums.length;

        if (n == 0) {
            return -1;
        }

        int pivot = findIndexOfPivotElement(nums);

        // If array is not rotated
        if (pivot == -1) {
            return binarySearch(nums, 0, n - 1, target);
        }

        // First sorted portion
        if (target >= nums[0] && target <= nums[pivot]) {
            return binarySearch(nums, 0, pivot, target);
        }

        // Second sorted portion
        return binarySearch(nums, pivot + 1, n - 1, target);
    }

    public static void main(String[] args) {

        int[] array = {5, 1, 3};
        int target = 5;

        int result = searchingPivot(array, target);

        System.out.println("Target found at index: " + result);
    }
}
