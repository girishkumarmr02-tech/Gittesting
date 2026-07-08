package javaProgram;

import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicates {
    public static void main(String[] args) {
//        int array[] = {1, 2, 2, 3, 4, 5, 5, 6, 6, 6, 7, 7};
//        Set<Integer> set = new LinkedHashSet<>();
//        for(int num : array){
//            set.add(num);
//        }
//        System.out.println(set);
//        int arra[] = {2,2,2,2,2,2,3,3,3,3,4,4,4,4,4,4,55,55,5,5,55,5,55,5,5,5,5,5};
//        Set<Integer> set = new LinkedHashSet<>();
//        for(int num : arra){
//            set.add(num);
//        }
//        System.out.println(set);

        int ark[] = {9,8,7,9,7,7,6,3,2,3,2,2,1,2,3};
        Set<Integer> set = new LinkedHashSet<>();
        for(int num : ark){
            set.add(num);
        }
        System.out.println(set);
    }
}