import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class MoveEvenBackUsingQueue {
    
    public static void main(String[] args) {
        
        Queue<Integer> q = new LinkedList<>(Arrays.asList(1,2,3,4,5,6));
        Queue<Integer> even = new LinkedList<>();

        int size = q.size();

        for (int i = 0; i < size; i++) {
            int curr = q.poll();
            if (curr%2 != 0) {
                q.add(curr);
            } else {
                even.add(curr);
            }
        }

        q.addAll(even);
        System.out.println(q);
    }
}
