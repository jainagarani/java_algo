package org.example;

import java.util.HashSet;
import java.util.Set;

public class SlidingWindow {
    public static void main(String[] args) {
        String s = "geeksforgeeks";
        Set<Character> set = new HashSet<>();
        int l =0,r =0, max =0;

        while(r < s.length()){
            if(!set.contains(s.charAt(r))){
                set.add(s.charAt(r));
                r++;
                if(set.size() > max){
                    System.out.println(s.subSequence(l,r));
                }
                max = Math.max(max, set.size());

            }else{
                set.remove(s.charAt(l));
                l++;
            }
        }

        System.out.println("longest subsequence "+max);
        set.stream().forEach(System.out::println);

    }
}
