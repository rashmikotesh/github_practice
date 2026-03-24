package com.example.DSA;

import java.util.List;

public class ReverseString {

    public static void main(String[] args) {
        String str="Hello";
        //approach 1
        String result="";
        for(int i=str.length()-1;i>=0;i--){
            result=result+str.charAt(i);
        }
        System.out.println(result);

        //approach 2
        StringBuilder str1=new StringBuilder(str);
        System.out.println(str1.reverse());


    }
}
