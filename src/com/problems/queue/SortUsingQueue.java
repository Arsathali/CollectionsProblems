import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class SortUsingQueue {
    
    public static void main(String[] args) {
        
        Queue<Integer> q = new LinkedList<>(Arrays.asList(3, 1, 4, 2));

        sortQueue(q);
        System.out.println(q);
    }

    static void sortQueue(Queue<Integer> queue) {
        int size = queue.size();

        for(int i=0; i<size; i++){
            int min = minimumcalc(queue,size-i);
            
            boolean isRemoved = false;

            for(int j=0; j<size; j++){
                int curr = queue.poll();
                if(curr==min && !isRemoved){
                    isRemoved = true;
                }else{
                    queue.add(curr);
                }
            }
            queue.add(min);
        }
    }

    static int minimumcalc(Queue<Integer> queue, int k) {

        int min = Integer.MAX_VALUE;
        int n = queue.size();
        for(int i=0; i<n;i++){
            int curr = queue.poll();
            if(i < k && curr < min){
                min = curr;
            }
            queue.add(curr);
        }
        return min;
    }
}
