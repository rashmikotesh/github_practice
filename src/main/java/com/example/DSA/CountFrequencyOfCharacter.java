package com.example.DSA;

import java.util.HashMap;
import java.util.Map;

public class CountFrequencyOfCharacter {

    public static void main(String[] args) {
        String str="xjhixstyuxdjkcm";
        Map<Character,Integer> map=new HashMap<>();
        for(int i=0;i<=str.length()-1;i++){
            map.put(str.charAt(i),map.getOrDefault(str.charAt(i),0)+1);
        }
        for(Map.Entry<Character, Integer> entry:map.entrySet()){
            System.out.println(entry.getKey() + " " + entry.getValue());

        }
    }
}
