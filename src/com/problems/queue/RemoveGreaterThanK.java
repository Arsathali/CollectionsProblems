import java.util.*;

public class RemoveGreaterThanK {
    public static void removeGreaterThanK(Queue<Integer> q, int k) {
        int size = q.size();

        for (int i = 0; i < size; i++) {
            int val = q.poll();
            if (val <= k) {
                q.add(val); 
            }
            
        }
    }

    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>(Arrays.asList(1, 5, 3, 7, 2));
        int k = 4;

        removeGreaterThanK(q, k);
        System.out.println(q);
    }
}
