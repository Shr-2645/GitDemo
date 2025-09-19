package collection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class LinkedList {
    public static void main(String[] args) {
        List<String> stateList = new ArrayList<>();
        stateList.add("VA");
        stateList.add("MA");
        stateList.add("WI");
        stateList.addAll(List.of("IL", "MD"));

        System.out.println(stateList.get(1));
        System.out.println(stateList.isEmpty());
        System.out.println(stateList.size());

        Iterator iterator = stateList.iterator();
        while(iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
}
