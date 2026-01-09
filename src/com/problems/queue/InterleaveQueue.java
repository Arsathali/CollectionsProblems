import java.util.Queue;
import java.util.LinkedList;

public class InterleaveQueue {
    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>();

        
        for (int i = 1; i <= 6; i++) {
            queue.add(i);
        }

        int size = queue.size();
        int half = size / 2;

        Queue<Integer> firstHalf = new LinkedList<>();

        for (int i = 0; i < half; i++) {
            firstHalf.add(queue.poll());
        }

  
        while (!firstHalf.isEmpty()) {
            queue.add(firstHalf.poll()); 
            queue.add(queue.poll()); 
        }

        System.out.println(queue);
    }
}
