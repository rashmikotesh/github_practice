package com.example.DSA;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Anagrams {
    public static void main(String[] args) {
      String str1="listen";
      String  str2="silent";
     char[] char1=str2.toCharArray();
     char[] char2=str1.toCharArray();
    Arrays.sort(char1);
    Arrays.sort(char2);
        System.out.println(char1.equals(char2));
    }
}
