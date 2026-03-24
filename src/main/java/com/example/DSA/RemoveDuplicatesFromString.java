package com.example.DSA;

import javax.print.DocFlavor;
import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicatesFromString {
    public static void main(String[] args) {
        String  str1="programming";
        Set<Character> set=new HashSet<>();
        StringBuilder str2=new StringBuilder();
        for(int i=0;i<str1.length()-1;i++){
            Character ch=str1.charAt(i);
            if(!set.contains(ch)){
               str2.append(ch);
               set.add(ch);
            }
        }
        System.out.println(str2.toString());

    }
}
