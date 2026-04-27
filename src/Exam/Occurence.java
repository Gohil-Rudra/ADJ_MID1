package Exam;

import java.util.*;

public class Occurence {

    static HashMap<String,Integer> map = new HashMap<>();
    static void findOccurence(String s){
        String[] words = s.split(" ");

        for (String word : words){
            if (map.containsKey(word)){
                map.put(word,1 + map.get(word));
            }else{
                map.put(word,1);
            }
        }
    }

    public static void main(String[] args) throws Exception{

        findOccurence("Hello Hello How are you you ");
        System.out.println(map);

    }
}
