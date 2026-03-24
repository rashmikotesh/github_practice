package com.example.DSA;

import java.util.Arrays;

public class FindSecondlargestElementInArray {
    public static void main(String[] args) {
        int[] arr={1,5,7,4,4};
        Arrays.sort(arr);
        System.out.println(arr[arr.length-2]);
        int largest=arr[arr.length-1];
        int secondLargest=-1;
        for(int i = arr.length-2;i<arr.length-1;i--){
            if(arr[i]!=largest){
                secondLargest=arr[i];
                break;
            }
        }
        System.out.println("secondLargest" +secondLargest);

    }
}
