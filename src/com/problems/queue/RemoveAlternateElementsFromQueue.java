import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class RemoveAlternateElementsFromQueue {

    public static void main(String[] args) {
        
        Queue<Integer> q = new LinkedList<>(Arrays.asList(1,2,3,4,5,6));

        int size = q.size();

        for(int i=0; i<size; i++){
            int curr = q.poll();
            if(i%2==0){
                q.add(curr);
            }
        }

        System.out.println(q);
    }
}
