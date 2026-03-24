package com.example.DSA;

import java.util.HashMap;
import java.util.Map;

public class FindFirstNonRepeatingCharacter {

    public static void main(String[] args) {
        String str="aadnmmdjljdnkl";
        char char1=nonRepeating(str);
        System.out.println(char1);


    }
    public static char nonRepeating(String  str){
        Map<Character,Integer> map=new HashMap<>();
        for(char ch:str.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        for(char ch:str.toCharArray()){

            if(map.get(ch) ==1){
                return ch;
            }
        }
        return 0;

    }
}
