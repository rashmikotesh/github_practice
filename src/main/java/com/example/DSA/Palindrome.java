package com.example.DSA;

public class Palindrome {
    public static void main(String[] args) {
        String str="madamss";
        boolean result=isPalindrome(str);
        System.out.println(result);

        //2nd approach
        boolean result1=isPalindrome1(str);
        System.out.println(result);
    }
    public static boolean isPalindrome(String  str){
        String str1="";
        for(int i=str.length()-1;i>=0;i--){
            str1=str1+str.charAt(i);
        }

        if(str.equals(str1)){
            return true;
        }else {
           return false;
        }

    }
    public static boolean isPalindrome1(String  str){
        int left=0,right=str.length()-1;
        while(left<right){
            if(str.charAt(left) != str.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;

    }
}
