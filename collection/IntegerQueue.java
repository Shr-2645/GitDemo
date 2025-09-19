package collection;

import java.util.Collections;
import java.util.Iterator;
import java.util.PriorityQueue;
import java.util.Queue;

public class IntegerQueue {
    public static void main(String[] args) {
        //sorts in natural order by default
        Queue<Integer> queue = new PriorityQueue<>();
       // Queue<Integer> Queue = new ArrayDeque<>();
       // Queue<Integer> queue = new PriorityQueue<>(Collections.reverseOrder());

        queue.add(10);
        queue.add(20);
        queue.add(30);
        queue.add(100);
        queue.add(23);
        queue.add(230);
        queue.add(139);
        queue.add(22);
        queue.add(318);

        //System.out.println(queue.remove());
       // System.out.println(queue.size());
       // System.out.println(queue.isEmpty());
        //System.out.println(queue.contains(20));
        //System.out.println(queue.peek());

        Iterator<Integer> iterator = queue.iterator();
        while(iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
}
