package ArraysProblems.Day7;

import java.util.Scanner;

public class findFirstRepeatingElement {
    public int firstRepeatElement(int[] nums){
        int i = 0;
        int n = nums.length;
        int firstelement = 0;
        for(int j = 0; j < n; j++){
            if(nums[i] != nums[j]){
                i++;
                nums[i] = nums[j];
            }else{
                firstelement = nums[i];
            }
        }
        return firstelement;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of an array : ");
        int size = sc.nextInt();

        int[] arr = new int[size];

        for(int i = 0; i < size; i++){
            System.out.print("Enter the value : ");
            arr[i] = sc.nextInt();
        }

        findFirstRepeatingElement obj = new findFirstRepeatingElement();
        int result = obj.firstRepeatElement(arr);
        System.out.println("First repeated element : " + result);

        sc.close();
    }
}
