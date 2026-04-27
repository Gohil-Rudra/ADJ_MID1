package Exam;
import java.util.*;

public class Distinct_String {
    static List<String> list = new ArrayList<>();

    static void perm(String in , String ans){
        if (in.length() == 0){
            list.add(ans);
            return;
        }

        for(int i=0;i<in.length();i++){
            char ch = in.charAt(i);
            String left = in.substring(0,i);
            String right = in.substring(i+1);
            perm(left+right,ans+ch);
        }
    }

    public static void main(String[] args){
        perm("abc","");
        System.out.println(list);
    }
}
