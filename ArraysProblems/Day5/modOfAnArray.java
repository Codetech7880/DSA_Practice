package ArraysProblems.Day5;

import java.util.HashMap;
import java.util.Scanner;

public class modOfAnArray {

    public static void findModeOfElement(int[] arr){
        HashMap<Integer, Integer> freq = new HashMap<>();

        for(int num : arr){
            freq.put(num, freq.getOrDefault(num, 0) +1);
        }
        for(int i : freq.keySet()){
            System.out.println(i + " --> " + freq.get(i));
        }

        int maxFreq = -1; 
        int maxFreqKey = -1;

        for(int key : freq.keySet()){
            int currentKey = key;
            int currentKeyFreq = freq.get(key);
            if(currentKeyFreq > maxFreq){
                maxFreq = currentKeyFreq;
                maxFreqKey = currentKey;
            }
        }

        System.out.println("Max frequency of the key : "+ maxFreqKey);
    }
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of an array : ");
        int size = sc.nextInt();

        int[] arr = new int[size];

        for(int i = 0; i < size; i++){
            System.out.print("Enter the value : ");
            arr[i] = sc.nextInt();
        }

        findModeOfElement(arr);

    }
}
