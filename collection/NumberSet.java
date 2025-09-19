package collection;

import java.util.*;

public class NumberSet {
    public static void main(String[] args) {
        //Set<Integer> nums = new HashSet<>();
        //Set<Integer> nums = new TreeSet<>(); // This treeset prints output in ascending order
        Set<Integer> nums = new TreeSet<>(Comparator.reverseOrder()); // This command prints order in descending order
        nums.add(5);
        nums.add(9);
        nums.add(10);
        nums.add(523);
        nums.add(9214);
        nums.add(130);
        nums.add(9); // it doesnot print this 9 output as it doesnot support duplicate value unlike arraylist

        Iterator numIterator = nums.iterator();
        while(numIterator.hasNext()) {
            System.out.println(numIterator.next());

        }
    }
}
